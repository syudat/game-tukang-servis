package com.game.kausar

import android.content.Context

/** Kategori barang di Toko Peralatan (urutan = urutan tampil). */
enum class Kategori(val judulRes: Int) {
    OBENG(R.string.kategori_obeng),
    SOLDER(R.string.kategori_solder),
    TANG(R.string.kategori_tang),
    ALAT_UKUR(R.string.kategori_alat_ukur),
    ALAT_KULKAS(R.string.kategori_alat_kulkas),
    SUKU_CADANG(R.string.kategori_suku_cadang)
}

/**
 * Satu barang toko. habisPakai = true berarti barang punya persediaan (stok)
 * yang berkurang saat dipakai (suku cadang dan freon). Selain itu alat dimiliki selamanya.
 */
class Barang(
    val id: String,
    val kategori: Kategori,
    val namaRes: Int,
    val deskripsiRes: Int,
    val harga: Int,
    val bawaan: Boolean,
    val habisPakai: Boolean,
    val perMeter: Boolean
)

object Katalog {
    val semua: List<Barang> = DataBarang.semua

    fun cari(id: String): Barang {
        for (b in semua) if (b.id == id) return b
        return semua[0]
    }

    /** Harga suku cadang naik seiring level; alat dan bahan lain tetap. */
    fun hargaSaatIni(b: Barang): Int {
        if (b.kategori != Kategori.SUKU_CADANG) return b.harga
        val tingkat = minOf(StatusGame.level, 10)
        val faktor = 1.0 + 0.12 * (tingkat - 1)
        return (Math.round(b.harga * faktor / 500.0) * 500L).toInt()
    }
}

/**
 * Syarat alat untuk satu langkah. Syarat terpenuhi bila pemain punya
 * salah satu barang di daftar ids.
 */
class Syarat(val ids: List<String>, val kategori: Kategori) {
    fun dimiliki(): Boolean {
        for (i in ids) if (StatusGame.punya(i)) return true
        return false
    }

    fun nama(ctx: Context): String {
        val pemisah = ctx.getString(R.string.pemisah_atau)
        return ids.joinToString(pemisah) { ctx.getString(Katalog.cari(it).namaRes) }
    }

    fun hargaTermurah(): Int {
        var m = Int.MAX_VALUE
        for (i in ids) {
            val h = Katalog.cari(i).harga
            if (h < m) m = h
        }
        return m
    }
}

/** Kumpulan syarat alat yang dipakai di seluruh game. */
object Perlu {
    val OBENG = Syarat(listOf(Id.OBENG_STANDAR, Id.OBENG_LISTRIK, Id.OBENG_KETOK, Id.OBENG_MAGNETIK), Kategori.OBENG)
    val OBENG_KECIL = Syarat(listOf(Id.OBENG_PRESISI, Id.OBENG_MAGNETIK), Kategori.OBENG)
    val OBENG_KETOK = Syarat(listOf(Id.OBENG_KETOK), Kategori.OBENG)
    val OBENG_LISTRIK = Syarat(listOf(Id.OBENG_LISTRIK), Kategori.OBENG)
    val SOLDER = Syarat(listOf(Id.SOLDER_STANDAR, Id.SOLDER_60W), Kategori.SOLDER)
    val SOLDER_60W = Syarat(listOf(Id.SOLDER_60W), Kategori.SOLDER)
    val SOLDER_UAP = Syarat(listOf(Id.SOLDER_UAP), Kategori.SOLDER)
    val TANG = Syarat(listOf(Id.TANG_BAWAAN, Id.TANG_POTONG, Id.TANG_CUCUT), Kategori.TANG)
    val TANG_POTONG = Syarat(listOf(Id.TANG_POTONG), Kategori.TANG)
    val TANG_CUCUT = Syarat(listOf(Id.TANG_CUCUT), Kategori.TANG)
    val AMPERE = Syarat(listOf(Id.TANG_AMPERE), Kategori.TANG)
    val TESTPEN = Syarat(listOf(Id.TESTPEN), Kategori.ALAT_UKUR)
    val MULTIMETER = Syarat(listOf(Id.MULTIMETER), Kategori.ALAT_UKUR)
    val KUNCI_PAS = Syarat(listOf(Id.KUNCI_PAS), Kategori.ALAT_KULKAS)
    val MANIFOLD = Syarat(listOf(Id.MANIFOLD), Kategori.ALAT_KULKAS)
    val POMPA_VAKUM = Syarat(listOf(Id.POMPA_VAKUM), Kategori.ALAT_KULKAS)
}

/** Pola langkah perbaikan untuk satu kerusakan. */
enum class Pola { SOLDER, OBENG, KUNCI, KABEL, FREON, KECIL, PANAS, MODUL, BACKLIGHT }

/** Satu jenis kerusakan. khusus = alat khusus: tanpa alat ini pekerjaan tidak bisa diambil. */
class Kerusakan(
    val id: String,
    val alat: JenisAlat,
    val levelMin: Int,
    val namaRes: Int,
    val gejalaRes: Int,
    val bagianId: String,
    val jumlah: Int,
    val pola: Pola,
    val khusus: List<Syarat>,
    val upahKali: Float,
    val ukurArus: Boolean
)

object DaftarKerusakan {
    fun cari(id: String): Kerusakan? {
        for (k in DataKerusakan.semua) if (k.id == id) return k
        return null
    }

    fun untuk(alat: JenisAlat, level: Int): List<Kerusakan> {
        val hasil = ArrayList<Kerusakan>()
        for (k in DataKerusakan.semua) if (k.alat == alat && k.levelMin <= level) hasil.add(k)
        return hasil
    }
}

enum class JenisLangkah { BIASA, BAUT, DIAGNOSIS, PILIH, GANTI, UJI }

/** Satu pilihan alat/cara pada langkah bertipe PILIH. */
class Opsi(val labelRes: Int, val syarat: Syarat?, val benar: Boolean, val alasanRes: Int)

/** Satu cara diagnosis; akurasi 1 = pasti. */
class MetodeDiagnosis(val labelRes: Int, val syarat: Syarat?, val akurasi: Float)

/** Satu langkah perbaikan yang sudah siap ditampilkan. */
class Langkah(
    val teks: String,
    val jenis: JenisLangkah,
    val syarat: List<Syarat> = emptyList(),
    val ketuk: Int = 1,
    val bisaListrik: Boolean = false,
    val opsi: List<Opsi> = emptyList(),
    val bagian: Barang? = null,
    val jumlahBagian: Int = 1
)
