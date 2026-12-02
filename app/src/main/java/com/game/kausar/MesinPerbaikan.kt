package com.game.kausar

import android.content.Context
import android.os.Handler
import android.os.Looper
import kotlin.random.Random

enum class StatusHasil { NETRAL, BERHASIL, GAGAL }

/** Hasil satu aksi pemain. struktur = true bila daftar langkah berubah. */
class Hasil(val pesan: String, val status: StatusHasil, val struktur: Boolean = false)

/** Aturan permainan untuk satu layar perbaikan. */
class MesinPerbaikan(private val ctx: Context, val job: Pekerjaan) {

    var langkah: List<Langkah> = BangunLangkah.daftar(ctx, job)
        private set

    fun muatUlang() {
        langkah = BangunLangkah.daftar(ctx, job)
    }

    /** 0 = belum, 1 = langkah aktif, 2 = selesai. */
    fun status(i: Int): Int {
        if (job.selesai || i < job.langkah) return 2
        return if (i == job.langkah) 1 else 0
    }

    fun targetKetuk(l: Langkah): Int {
        return if (l.bisaListrik && StatusGame.punya(Id.OBENG_LISTRIK)) (l.ketuk + 1) / 2 else l.ketuk
    }

    /** Pesan penghalang untuk langkah i, atau null bila langkah bisa dikerjakan. */
    fun penghalang(i: Int): String? {
        val l = langkah[i]
        for (s in l.syarat) {
            if (!s.dimiliki()) {
                return ctx.getString(R.string.pesan_butuh_alat, s.nama(ctx), ctx.getString(s.kategori.judulRes))
            }
        }
        if (l.jenis == JenisLangkah.GANTI && !job.gratisBagian) {
            val b = l.bagian ?: return null
            val perlu = maxOf(0, l.jumlahBagian - StatusGame.stok(b.id))
            val biaya = perlu * Katalog.hargaSaatIni(b)
            if (biaya > StatusGame.saldo) {
                return ctx.getString(
                    R.string.pesan_saldo_kurang_bagian,
                    ctx.getString(b.namaRes),
                    Format.rupiah(ctx, biaya),
                    Format.rupiah(ctx, StatusGame.saldo)
                )
            }
        }
        return null
    }

    private fun pesanLanjut(selesai: String, berikut: Int): String {
        return if (berikut < langkah.size) {
            ctx.getString(R.string.pesan_langkah_selesai, selesai, langkah[berikut].teks)
        } else {
            ctx.getString(R.string.pesan_langkah_terakhir, selesai)
        }
    }

    private fun selesaiLangkah(i: Int): Hasil {
        val teks = langkah[i].teks
        job.langkah = i + 1
        job.ketuk = 0
        StatusGame.simpanProgres(job)
        return Hasil(pesanLanjut(teks, job.langkah), StatusHasil.BERHASIL)
    }

    /** Menjalankan langkah biasa, baut, ganti, uji, dan diagnosis yang sudah pasti. */
    fun jalankan(i: Int): Hasil {
        val l = langkah[i]
        val halangan = penghalang(i)
        if (halangan != null) return Hasil(halangan, StatusHasil.GAGAL)
        return when (l.jenis) {
            JenisLangkah.BAUT -> kerjakanBaut(i, l)
            JenisLangkah.GANTI -> kerjakanGanti(i, l)
            JenisLangkah.UJI -> kerjakanUji()
            JenisLangkah.DIAGNOSIS -> diagnosaPasti(i)
            JenisLangkah.PILIH -> Hasil("", StatusHasil.NETRAL)
            JenisLangkah.BIASA -> {
                if (l.syarat.any { it.kategori == Kategori.SOLDER }) SoundManager.playSolder()
                selesaiLangkah(i)
            }
        }
    }

    private fun kerjakanBaut(i: Int, l: Langkah): Hasil {
        val target = targetKetuk(l)
        job.ketuk += 1
        if (job.ketuk >= target) {
            SoundManager.playObengKlik()
            return selesaiLangkah(i)
        }
        SoundManager.playObeng()
        StatusGame.simpanProgres(job)
        return Hasil(ctx.getString(R.string.pesan_baut_sebagian, job.ketuk, target), StatusHasil.NETRAL)
    }

    private fun kerjakanGanti(i: Int, l: Langkah): Hasil {
        val b = l.bagian ?: return Hasil("", StatusHasil.NETRAL)
        val nama = ctx.getString(b.namaRes)
        val harga = Katalog.hargaSaatIni(b)
        val info: String
        if (job.gratisBagian) {
            info = ctx.getString(R.string.pesan_bagian_gratis, nama)
        } else {
            val stok = StatusGame.stok(b.id)
            if (stok >= l.jumlahBagian) {
                StatusGame.pakaiStok(b.id, l.jumlahBagian)
                info = ctx.getString(R.string.pesan_pakai_stok, nama)
            } else {
                // Persediaan kurang: sisanya dibeli langsung, biaya dipotong dari saldo.
                val biaya = (l.jumlahBagian - stok) * harga
                StatusGame.pakaiStok(b.id, stok)
                StatusGame.kurangiSaldo(biaya)
                SoundManager.playUang()
                info = ctx.getString(R.string.pesan_beli_langsung, nama, Format.rupiah(ctx, biaya))
            }
        }
        val benar = job.dugaanId == job.kerusakan.id
        job.tagihBagian = if (benar && !job.gratisBagian) harga * l.jumlahBagian else 0
        val hasil = selesaiLangkah(i)
        return Hasil(info + " " + hasil.pesan, StatusHasil.BERHASIL)
    }

    private fun kerjakanUji(): Hasil {
        val nama = ctx.getString(job.alat.namaRes)
        val benar = job.dugaanId == job.kerusakan.id
        if (!benar) {
            val sebenarnya = ctx.getString(job.kerusakan.namaRes)
            job.kesalahan += 1
            job.mulaiUlangSetelahGagal()
            StatusGame.simpanProgres(job)
            muatUlang()
            return Hasil(ctx.getString(R.string.hasil_gagal_uji, nama, sebenarnya), StatusHasil.GAGAL, true)
        }
        // Berhasil: hitung upah, potongan kesalahan, dan penggantian suku cadang.
        val potongPersen = minOf(50, job.kesalahan * 10)
        val upahBersih = (job.upah * (100 - potongPersen) / 100 / 500) * 500
        val potongan = job.upah - upahBersih
        val tagih = job.tagihBagian
        val total = upahBersih + tagih
        StatusGame.tambahSaldo(total)
        val xpDapat = StatusGame.xpPekerjaan(job.level)
        StatusGame.tambahXp(xpDapat)
        job.langkah = langkah.size
        StatusGame.tandaiSelesai(job)
        // Bunyi alat saat uji nyala berhasil: kipas berputar, kulkas berdengung, HP menyala.
        when (job.alat) {
            JenisAlat.KIPAS -> SoundManager.playKipas()
            JenisAlat.KULKAS -> SoundManager.playKulkas()
            JenisAlat.HP -> SoundManager.playHp()
            JenisAlat.AC -> SoundManager.playAc()
            JenisAlat.TV -> SoundManager.playTv()
            JenisAlat.MESIN_CUCI -> SoundManager.playMesinCuci()
            JenisAlat.RICE_COOKER -> SoundManager.playRiceCooker()
            else -> {}
        }
        SoundManager.playUang()
        var pesan = ctx.getString(
            R.string.hasil_berhasil, nama, job.merek,
            Format.rupiah(ctx, upahBersih), Format.rupiah(ctx, tagih), Format.rupiah(ctx, potongan),
            Format.rupiah(ctx, total), xpDapat
        )
        val bonus = StatusGame.cekNaikLevel(ctx)
        if (bonus > 0) {
            // Fanfare naik level dimainkan setelah lonceng berhasil selesai.
            Handler(Looper.getMainLooper()).postDelayed({ SoundManager.playNaikLevel() }, 2500)
            pesan = pesan + "\n" + ctx.getString(
                R.string.hasil_naik_level, StatusGame.level - 1, StatusGame.level, Format.rupiah(ctx, bonus)
            )
        }
        return Hasil(pesan, StatusHasil.BERHASIL)
    }

    /** Diagnosis ketika kerusakan sudah diketahui dari uji nyala yang gagal. */
    private fun diagnosaPasti(i: Int): Hasil {
        if (!job.diagnosisPasti) return Hasil("", StatusHasil.NETRAL)
        return selesaiDiagnosis(i, job.kerusakan, true)
    }

    /** Diagnosis dengan cara yang dipilih pemain. */
    fun diagnosa(i: Int, metode: MetodeDiagnosis): Hasil {
        val sy = metode.syarat
        if (sy != null && !sy.dimiliki()) return belumPunya(sy)
        val benar = metode.akurasi >= 1f || Random.nextFloat() < metode.akurasi
        val lain = ArrayList<Kerusakan>()
        for (k in DaftarKerusakan.untuk(job.alat, job.level)) if (k.id != job.kerusakan.id) lain.add(k)
        val dugaan = if (benar || lain.isEmpty()) job.kerusakan else lain[Random.nextInt(lain.size)]
        return selesaiDiagnosis(i, dugaan, metode.akurasi >= 1f)
    }

    private fun selesaiDiagnosis(i: Int, dugaan: Kerusakan, pasti: Boolean): Hasil {
        job.dugaanId = dugaan.id
        job.diagnosisSelesai = true
        if (pasti) job.diagnosisPasti = true
        job.langkah = i + 1
        job.ketuk = 0
        StatusGame.simpanProgres(job)
        muatUlang()
        val nama = ctx.getString(dugaan.namaRes)
        val teks = ctx.getString(if (pasti) R.string.hasil_diag_pasti else R.string.hasil_diag_dugaan, nama)
        val lanjut = if (job.langkah < langkah.size) ctx.getString(R.string.pesan_langkah_terakhir, langkah[job.langkah].teks) else ""
        return Hasil(teks + " " + lanjut, StatusHasil.BERHASIL, true)
    }

    private fun belumPunya(sy: Syarat): Hasil {
        return Hasil(
            ctx.getString(R.string.pesan_belum_punya, sy.nama(ctx), ctx.getString(sy.kategori.judulRes)),
            StatusHasil.GAGAL
        )
    }

    /** Memilih salah satu alat/cara pada langkah bertipe PILIH. */
    fun pilih(i: Int, o: Opsi): Hasil {
        val sy = o.syarat
        if (sy != null && !sy.dimiliki()) return belumPunya(sy)
        if (!o.benar) {
            job.kesalahan += 1
            StatusGame.simpanProgres(job)
            return Hasil(ctx.getString(o.alasanRes), StatusHasil.GAGAL)
        }
        if (o.labelRes == R.string.opsi_solder) SoundManager.playSolder()
        return selesaiLangkah(i)
    }

    fun mulaiUlang(): Hasil {
        job.mulaiUlang()
        StatusGame.simpanProgres(job)
        muatUlang()
        return Hasil(ctx.getString(R.string.pesan_ulang), StatusHasil.NETRAL, true)
    }
}
