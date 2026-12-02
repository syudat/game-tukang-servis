package com.game.kausar

import android.content.Context

/**
 * Menyusun daftar langkah perbaikan yang berurutan seperti di dunia nyata.
 * Susunan: langkah bongkar, diagnosis, langkah perbaikan khusus kerusakan
 * (muncul setelah diagnosis), langkah rakit, lalu uji nyala.
 */
object BangunLangkah {

    val metodeDiagnosis: List<MetodeDiagnosis> = listOf(
        MetodeDiagnosis(R.string.diag_multimeter, Perlu.MULTIMETER, 1f),
        MetodeDiagnosis(R.string.diag_testpen, Perlu.TESTPEN, 0.75f),
        MetodeDiagnosis(R.string.diag_tebak, null, 0.4f)
    )

    /** Daftar langkah sesuai keadaan pekerjaan saat ini. */
    fun daftar(ctx: Context, job: Pekerjaan): List<Langkah> {
        val d: Kerusakan? = if (job.diagnosisSelesai) DaftarKerusakan.cari(job.dugaanId) else null
        return bangun(ctx, job, d)
    }

    /** Daftar langkah seandainya diagnosis tepat (untuk menghitung kebutuhan alat). */
    fun jalurBenar(ctx: Context, job: Pekerjaan): List<Langkah> = bangun(ctx, job, job.kerusakan)

    private fun bangun(ctx: Context, job: Pekerjaan, d: Kerusakan?): List<Langkah> {
        val hasil = ArrayList<Langkah>()
        hasil.addAll(pra(ctx, job))
        val judulDiagnosis = if (job.diagnosisPasti) {
            ctx.getString(R.string.l_diagnosis_ulang, ctx.getString(job.kerusakan.namaRes))
        } else {
            ctx.getString(R.string.l_diagnosis)
        }
        hasil.add(Langkah(judulDiagnosis, JenisLangkah.DIAGNOSIS))
        if (d != null) hasil.addAll(perbaikan(ctx, job, d))
        hasil.addAll(pasca(ctx, job))
        return hasil
    }

    private fun syaratObeng(a: JenisAlat): Syarat = if (a.kecil) Perlu.OBENG_KECIL else Perlu.OBENG

    private fun pra(ctx: Context, job: Pekerjaan): List<Langkah> {
        val a = job.alat
        val l = ArrayList<Langkah>()
        if (job.berkarat) {
            val opsi = listOf(
                Opsi(R.string.opsi_ketok, Perlu.OBENG_KETOK, true, 0),
                Opsi(R.string.opsi_obeng_biasa, Perlu.OBENG, false, R.string.alasan_obeng_slek),
                Opsi(R.string.opsi_obeng_listrik, Perlu.OBENG_LISTRIK, false, R.string.alasan_listrik_karat)
            )
            l.add(Langkah(ctx.getString(R.string.l_baut_berkarat, ctx.getString(a.namaRes)), JenisLangkah.PILIH, opsi = opsi))
        } else {
            l.add(Langkah(ctx.getString(a.lepasBautRes), JenisLangkah.BAUT, listOf(syaratObeng(a)), a.jumlahBaut, !a.kecil))
        }
        l.add(Langkah(ctx.getString(a.bukaPenutupRes), JenisLangkah.BIASA))
        // Semakin tinggi level, semakin banyak langkah persiapan.
        if (job.level >= 3) l.add(Langkah(ctx.getString(R.string.l_tandai_kabel), JenisLangkah.BIASA))
        if (job.level >= 5) l.add(Langkah(ctx.getString(R.string.l_bersihkan), JenisLangkah.BIASA))
        return l
    }

    private fun pasca(ctx: Context, job: Pekerjaan): List<Langkah> {
        val a = job.alat
        val l = ArrayList<Langkah>()
        if (job.level >= 7) {
            l.add(Langkah(ctx.getString(R.string.l_ukur_akhir), JenisLangkah.BIASA, listOf(Perlu.MULTIMETER)))
        }
        l.add(Langkah(ctx.getString(a.pasangPenutupRes), JenisLangkah.BIASA))
        l.add(Langkah(ctx.getString(a.pasangBautRes), JenisLangkah.BAUT, listOf(syaratObeng(a)), a.jumlahBaut, !a.kecil))
        l.add(Langkah(ctx.getString(a.ujiRes), JenisLangkah.UJI))
        return l
    }

    private fun biasa(teks: String, vararg s: Syarat): Langkah = Langkah(teks, JenisLangkah.BIASA, s.toList())

    /** Langkah khusus untuk memperbaiki kerusakan d. */
    private fun perbaikan(ctx: Context, job: Pekerjaan, d: Kerusakan): List<Langkah> {
        val bagian = Katalog.cari(d.bagianId)
        val nama = ctx.getString(bagian.namaRes)
        val ganti = if (d.jumlah > 1) {
            Langkah(ctx.getString(R.string.l_ganti_bagian_jumlah, nama, d.jumlah), JenisLangkah.GANTI, bagian = bagian, jumlahBagian = d.jumlah)
        } else {
            Langkah(ctx.getString(R.string.l_ganti_bagian, nama), JenisLangkah.GANTI, bagian = bagian, jumlahBagian = d.jumlah)
        }
        val l = ArrayList<Langkah>()
        when (d.pola) {
            Pola.SOLDER -> {
                l.add(biasa(ctx.getString(R.string.l_lepas_kabel_bagian, nama), Perlu.TANG))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_solder_bagian, nama), Perlu.SOLDER))
            }
            Pola.OBENG -> {
                l.add(biasa(ctx.getString(R.string.l_lepas_kabel_bagian, nama), Perlu.TANG))
                l.add(biasa(ctx.getString(R.string.l_lepas_dudukan, nama), Perlu.OBENG))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_pasang_dudukan, nama), Perlu.OBENG))
                l.add(biasa(ctx.getString(R.string.l_sambung_solder, nama), Perlu.SOLDER))
            }
            Pola.KUNCI -> {
                l.add(biasa(ctx.getString(R.string.l_lepas_kabel_bagian, nama), Perlu.TANG))
                l.add(biasa(ctx.getString(R.string.l_lepas_dudukan_kunci, nama), Perlu.KUNCI_PAS))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_pasang_kembali_kunci, nama), Perlu.KUNCI_PAS, Perlu.TANG))
                if (job.ukurArus) l.add(biasa(ctx.getString(R.string.l_ukur_arus, nama), Perlu.AMPERE))
            }
            Pola.KABEL -> {
                l.add(biasa(ctx.getString(R.string.l_kabel_lepas), Perlu.TANG))
                if (d.alat.kabelTebal) {
                    l.add(biasa(ctx.getString(R.string.l_kabel_potong_tebal), Perlu.TANG_POTONG))
                } else {
                    l.add(biasa(ctx.getString(R.string.l_kabel_potong), Perlu.TANG))
                }
                l.add(ganti)
                val opsi = listOf(
                    Opsi(R.string.opsi_solder, Perlu.SOLDER, true, 0),
                    Opsi(R.string.opsi_pilin, Perlu.TANG, false, R.string.alasan_pilin)
                )
                l.add(Langkah(ctx.getString(R.string.l_kabel_sambung), JenisLangkah.PILIH, opsi = opsi))
            }
            Pola.FREON -> {
                l.add(biasa(ctx.getString(R.string.l_freon_manifold), Perlu.MANIFOLD))
                l.add(biasa(ctx.getString(R.string.l_freon_baca), Perlu.MANIFOLD))
                l.add(biasa(ctx.getString(R.string.l_freon_tambal), Perlu.SOLDER_60W))
                val opsi = listOf(
                    Opsi(R.string.opsi_vakum, Perlu.POMPA_VAKUM, true, 0),
                    Opsi(R.string.opsi_tanpa_vakum, null, false, R.string.alasan_tanpa_vakum)
                )
                l.add(Langkah(ctx.getString(R.string.l_freon_vakum), JenisLangkah.PILIH, opsi = opsi))
                l.add(ganti)
            }
            Pola.KECIL -> {
                l.add(biasa(ctx.getString(R.string.l_kecil_lepas, nama), Perlu.TANG_CUCUT))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_kecil_pasang, nama), Perlu.TANG_CUCUT))
            }
            Pola.PANAS -> {
                l.add(biasa(ctx.getString(R.string.l_panas_lepas, nama), Perlu.SOLDER_UAP))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_panas_pasang, nama), Perlu.SOLDER_UAP))
            }
            Pola.MODUL -> {
                l.add(biasa(ctx.getString(R.string.l_modul_lepas_konektor, nama), Perlu.TANG_CUCUT))
                l.add(biasa(ctx.getString(R.string.l_modul_lepas_baut, nama), Perlu.OBENG))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_modul_pasang_baut, nama), Perlu.OBENG))
                l.add(biasa(ctx.getString(R.string.l_modul_pasang_konektor, nama), Perlu.TANG_CUCUT))
            }
            Pola.BACKLIGHT -> {
                l.add(biasa(ctx.getString(R.string.l_backlight_lepas_panel), Perlu.OBENG))
                l.add(biasa(ctx.getString(R.string.l_backlight_lepas_led), Perlu.TANG_CUCUT))
                l.add(ganti)
                l.add(biasa(ctx.getString(R.string.l_backlight_solder), Perlu.SOLDER_60W))
                l.add(biasa(ctx.getString(R.string.l_backlight_pasang_panel), Perlu.OBENG))
            }
        }
        return l
    }

    /**
     * Perkiraan tambahan modal (alat yang kurang + suku cadang) agar pekerjaan bisa
     * diselesaikan. Dipakai untuk mendeteksi pemain yang kehabisan modal.
     */
    fun kekurangan(ctx: Context, job: Pekerjaan): Int {
        if (job.selesai) return 0
        val kurang = ArrayList<Syarat>()
        for (s in job.syaratAmbil()) if (!s.dimiliki() && !kurang.contains(s)) kurang.add(s)
        for (l in jalurBenar(ctx, job)) {
            for (s in l.syarat) if (!s.dimiliki() && !kurang.contains(s)) kurang.add(s)
            for (o in l.opsi) {
                val sy = o.syarat
                if (o.benar && sy != null && !sy.dimiliki() && !kurang.contains(sy)) kurang.add(sy)
            }
        }
        var total = 0
        for (s in kurang) total += s.hargaTermurah()
        if (!job.gratisBagian) {
            val b = Katalog.cari(job.kerusakan.bagianId)
            val perlu = maxOf(0, job.kerusakan.jumlah - StatusGame.stok(b.id))
            total += perlu * Katalog.hargaSaatIni(b)
        }
        return total
    }
}
