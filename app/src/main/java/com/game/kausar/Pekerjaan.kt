package com.game.kausar

import android.content.Context

/** Satu pekerjaan servis beserta progres pengerjaannya. */
class Pekerjaan(
    val indeks: Int,
    val level: Int,
    val alat: JenisAlat,
    val merek: String,
    val varian: String,
    val kerusakan: Kerusakan,
    val upah: Int,
    val berkarat: Boolean,
    val ukurArus: Boolean,
    val gratisBagian: Boolean
) {
    // ---- progres (disimpan ke SharedPreferences)
    var langkah = 0
    var ketuk = 0
    var diagnosisSelesai = false
    var dugaanId = ""
    var diagnosisPasti = false
    var kesalahan = 0
    var tagihBagian = 0
    var selesai = false

    val nomor: Int
        get() = indeks + 1

    fun serialisasi(): String {
        val p = listOf(langkah, ketuk, if (diagnosisSelesai) 1 else 0, dugaanId, if (diagnosisPasti) 1 else 0, kesalahan, tagihBagian)
        return p.joinToString("|")
    }

    fun muat(s: String) {
        if (s.isEmpty()) return
        val p = s.split("|")
        if (p.size < 7) return
        langkah = p[0].toIntOrNull() ?: 0
        ketuk = p[1].toIntOrNull() ?: 0
        diagnosisSelesai = p[2] == "1"
        dugaanId = p[3]
        diagnosisPasti = p[4] == "1"
        kesalahan = p[5].toIntOrNull() ?: 0
        tagihBagian = p[6].toIntOrNull() ?: 0
    }

    /** Alat khusus yang wajib dimiliki sebelum pekerjaan ini boleh diambil. */
    fun syaratAmbil(): List<Syarat> {
        val hasil = ArrayList<Syarat>()
        for (s in kerusakan.khusus) if (!hasil.contains(s)) hasil.add(s)
        if (berkarat && !hasil.contains(Perlu.OBENG_KETOK)) hasil.add(Perlu.OBENG_KETOK)
        if (ukurArus && !hasil.contains(Perlu.AMPERE)) hasil.add(Perlu.AMPERE)
        return hasil
    }

    /** Mulai ulang dari langkah pertama. Pengetahuan diagnosis pasti tetap disimpan. */
    fun mulaiUlang() {
        langkah = 0
        ketuk = 0
        diagnosisSelesai = false
        dugaanId = ""
        tagihBagian = 0
    }

    /** Dipakai setelah uji nyala gagal: kerusakan sebenarnya sudah diketahui. */
    fun mulaiUlangSetelahGagal() {
        langkah = 0
        ketuk = 0
        diagnosisSelesai = false
        dugaanId = kerusakan.id
        diagnosisPasti = true
        tagihBagian = 0
    }
}

/** Pembuat pekerjaan acak. Hasilnya tetap sama untuk seed yang sama (bisa dimuat ulang). */
object GeneratorPekerjaan {
    const val UPAH_DARURAT = 12000

    /** Level 1 berisi 3 pekerjaan, Level 2 berisi 6, Level 3 berisi 9, Level 4 ke atas berisi 10 pekerjaan. Dibatasi 10 supaya level tinggi tetap bisa diselesaikan (tanpa batas, level 200 butuh 600 pekerjaan). */
    fun jumlah(level: Int): Int = minOf(3 * level, 10)

    private fun bulat500(x: Double): Int = (Math.round(x / 500.0) * 500L).toInt()

    fun buat(ctx: Context, level: Int, indeks: Int, seedLevel: Long, ganti: Int): Pekerjaan {
        val rnd = java.util.Random(seedLevel + indeks * 7919L + ganti * 104729L)
        val tingkat = minOf(level, 10)
        val faktor = 1.0 + 0.2 * (tingkat - 1)

        // Pilih jenis alat; jenis terbaru di level itu lebih sering muncul.
        var tertinggi = 1
        for (a in JenisAlat.values()) if (a.levelMin <= level && a.levelMin > tertinggi) tertinggi = a.levelMin
        val layak = ArrayList<JenisAlat>()
        for (a in JenisAlat.values()) {
            if (a.levelMin <= level) {
                layak.add(a)
                if (a.levelMin == tertinggi) layak.add(a)
            }
        }
        val alat = layak[rnd.nextInt(layak.size)]
        val daftarMerek = ctx.resources.getStringArray(alat.merekRes)
        val merek = daftarMerek[rnd.nextInt(daftarMerek.size)]
        val daftarVarian = ctx.resources.getStringArray(alat.varianRes)
        val batasVarian = minOf(daftarVarian.size, 1 + (level - 1) / 3)
        val varian = daftarVarian[rnd.nextInt(batasVarian)]
        val pilihanRusak = DaftarKerusakan.untuk(alat, level)
        val rusak = pilihanRusak[rnd.nextInt(pilihanRusak.size)]
        val acakKarat = rnd.nextInt(100)
        val acakUpah = rnd.nextDouble()

        if (ganti > 0) {
            // Pekerjaan ringan pengganti: kipas, kabel putus, suku cadang ditanggung pelanggan.
            val kipas = JenisAlat.KIPAS
            val m = ctx.resources.getStringArray(kipas.merekRes)
            val v = ctx.resources.getStringArray(kipas.varianRes)
            val k = DaftarKerusakan.cari("kipas_kabel") ?: rusak
            return Pekerjaan(indeks, level, kipas, m[rnd.nextInt(m.size)], v[0], k, UPAH_DARURAT, false, false, true)
        }

        val berkarat = level >= 4 && !alat.kecil && acakKarat < 25
        val arus = level >= 6 && rusak.ukurArus
        val dasar = alat.upahMin + acakUpah * (alat.upahMaks - alat.upahMin)
        val upah = bulat500(dasar * rusak.upahKali * faktor)
        return Pekerjaan(indeks, level, alat, merek, varian, rusak, upah, berkarat, arus, false)
    }
}
