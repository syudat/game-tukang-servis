package com.game.kausar

import android.content.Context
import android.content.SharedPreferences

enum class HasilBeli { SUKSES, SALDO_KURANG, SUDAH_PUNYA }

/**
 * Status seluruh permainan. Semua perubahan langsung disimpan ke SharedPreferences
 * sehingga progres tidak hilang saat aplikasi ditutup.
 */
object StatusGame {
    private const val PREF = "game_tukang_servis"
    private const val SALDO_AWAL = 1000000

    private lateinit var pref: SharedPreferences
    private var siap = false

    var saldo = SALDO_AWAL
        private set
    var level = 1
        private set
    var xp = 0
        private set
    var ukuranTeks = 1
        private set
    var suaraAktif = false
        private set

    private val alat = HashSet<String>()
    private var cacheLevel = -1
    private val cacheJobs = ArrayList<Pekerjaan>()

    /** Dipanggil dari setiap layar; aman dipanggil berulang. */
    fun init(ctx: Context) {
        if (siap) return
        pref = ctx.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        saldo = pref.getInt("saldo", SALDO_AWAL)
        level = pref.getInt("level", 1)
        xp = pref.getInt("xp", 0)
        ukuranTeks = pref.getInt("ukuran_teks", 1)
        suaraAktif = pref.getBoolean("suara_aktif", false)
        alat.clear()
        val tersimpan = pref.getString("alat", "") ?: ""
        for (id in tersimpan.split(",")) if (id.isNotEmpty()) alat.add(id)
        // Alat bawaan selalu dimiliki sejak awal.
        for (b in Katalog.semua) if (b.bawaan) alat.add(b.id)
        siap = true
    }

    // ---------------------------------------------------------- pengaturan
    fun faktorDariIndeks(i: Int): Float {
        return when (i) {
            0 -> 1.0f
            2 -> 1.3f
            else -> 1.15f
        }
    }

    /** Dibaca langsung dari penyimpanan (dipakai sebelum init, di attachBaseContext). */
    fun faktorSkala(ctx: Context): Float {
        val p = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        return faktorDariIndeks(p.getInt("ukuran_teks", 1))
    }

    fun aturUkuranTeks(i: Int) {
        ukuranTeks = i
        pref.edit().putInt("ukuran_teks", i).apply()
    }

    fun aturSuara(aktif: Boolean) {
        suaraAktif = aktif
        pref.edit().putBoolean("suara_aktif", aktif).apply()
    }

    // ---------------------------------------------------------- uang, xp, alat
    private fun simpanDasar() {
        pref.edit()
            .putInt("saldo", saldo)
            .putInt("level", level)
            .putInt("xp", xp)
            .putString("alat", alat.joinToString(","))
            .apply()
    }

    fun tambahSaldo(n: Int) {
        saldo += n
        simpanDasar()
    }

    fun kurangiSaldo(n: Int) {
        saldo -= n
        if (saldo < 0) saldo = 0
        simpanDasar()
    }

    fun tambahXp(n: Int) {
        xp += n
        simpanDasar()
    }

    fun xpPekerjaan(lv: Int): Int = 15 + 10 * lv

    fun bonusNaikLevel(lv: Int): Int = 25000 + 5000 * (lv - 1)

    fun punya(id: String): Boolean = alat.contains(id)

    fun stok(id: String): Int = pref.getInt("stok_" + id, 0)

    fun tambahStok(id: String, n: Int) {
        pref.edit().putInt("stok_" + id, stok(id) + n).apply()
    }

    fun pakaiStok(id: String, n: Int) {
        pref.edit().putInt("stok_" + id, maxOf(0, stok(id) - n)).apply()
    }

    fun beli(b: Barang): HasilBeli {
        if (!b.habisPakai && punya(b.id)) return HasilBeli.SUDAH_PUNYA
        val harga = Katalog.hargaSaatIni(b)
        if (saldo < harga) return HasilBeli.SALDO_KURANG
        saldo -= harga
        if (b.habisPakai) tambahStok(b.id, 1) else alat.add(b.id)
        simpanDasar()
        return HasilBeli.SUKSES
    }

    // ---------------------------------------------------------- pekerjaan
    private fun seedLevel(lv: Int): Long {
        val kunci = "seed_level_" + lv
        var s = pref.getLong(kunci, 0L)
        if (s == 0L) {
            s = System.nanoTime() xor 0x5DEECE66DL
            if (s == 0L) s = 1L
            pref.edit().putLong(kunci, s).apply()
        }
        return s
    }

    private fun muatBilaPerlu(ctx: Context) {
        if (cacheLevel == level && cacheJobs.isNotEmpty()) return
        cacheJobs.clear()
        val seed = seedLevel(level)
        val selesai = HashSet<Int>()
        val tersimpan = pref.getString("selesai_level_" + level, "") ?: ""
        for (t in tersimpan.split(",")) {
            val n = t.toIntOrNull()
            if (n != null) selesai.add(n)
        }
        val app = ctx.applicationContext
        for (i in 0 until GeneratorPekerjaan.jumlah(level)) {
            val ganti = pref.getInt("ganti_" + level + "_" + i, 0)
            val j = GeneratorPekerjaan.buat(app, level, i, seed, ganti)
            if (selesai.contains(i)) {
                j.selesai = true
                j.langkah = Int.MAX_VALUE
            } else {
                j.muat(pref.getString("progres_" + level + "_" + i, "") ?: "")
            }
            cacheJobs.add(j)
        }
        cacheLevel = level
    }

    fun daftarPekerjaan(ctx: Context): List<Pekerjaan> {
        muatBilaPerlu(ctx)
        return cacheJobs
    }

    fun jumlahSelesai(ctx: Context): Int {
        var n = 0
        for (j in daftarPekerjaan(ctx)) if (j.selesai) n++
        return n
    }

    fun simpanProgres(j: Pekerjaan) {
        pref.edit().putString("progres_" + j.level + "_" + j.indeks, j.serialisasi()).apply()
    }

    fun tandaiSelesai(j: Pekerjaan) {
        j.selesai = true
        val daftar = ArrayList<String>()
        for (x in cacheJobs) if (x.selesai) daftar.add(x.indeks.toString())
        pref.edit()
            .putString("selesai_level_" + j.level, daftar.joinToString(","))
            .remove("progres_" + j.level + "_" + j.indeks)
            .apply()
    }

    /** Bila semua pekerjaan level ini selesai: naik level. Mengembalikan bonus uang (0 = belum naik). */
    fun cekNaikLevel(ctx: Context): Int {
        for (j in daftarPekerjaan(ctx)) if (!j.selesai) return 0
        val bonus = bonusNaikLevel(level)
        level += 1
        saldo += bonus
        simpanDasar()
        return bonus
    }

    /** Ganti satu pekerjaan dengan pekerjaan ringan (dipakai saat modal habis). */
    fun gantiPekerjaan(ctx: Context, indeks: Int) {
        muatBilaPerlu(ctx)
        val kunci = "ganti_" + level + "_" + indeks
        val g = pref.getInt(kunci, 0) + 1
        pref.edit().putInt(kunci, g).remove("progres_" + level + "_" + indeks).apply()
        cacheJobs[indeks] = GeneratorPekerjaan.buat(ctx.applicationContext, level, indeks, seedLevel(level), g)
    }

    /** True bila semua pekerjaan yang tersisa membutuhkan modal lebih besar dari saldo. */
    fun macet(ctx: Context): Boolean {
        var adaBelum = false
        for (j in daftarPekerjaan(ctx)) {
            if (j.selesai) continue
            adaBelum = true
            if (saldo >= BangunLangkah.kekurangan(ctx, j)) return false
        }
        return adaBelum
    }
}
