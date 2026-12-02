package com.game.kausar

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import com.game.kausar.databinding.ActivityPerbaikanBinding
import com.game.kausar.databinding.ItemLangkahBinding

/** Layar perbaikan bertahap: setiap langkah adalah tombol. */
class PerbaikanActivity : BaseActivity() {

    companion object {
        const val EKSTRA_INDEKS = "indeks"
    }

    private lateinit var binding: ActivityPerbaikanBinding
    private lateinit var mesin: MesinPerbaikan
    private val daftarItem = ArrayList<ItemLangkahBinding>()
    /** Indeks langkah yang sedang tampil; -1 bila tidak ada tombol langkah. */
    private var langkahTampil = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val indeks = intent.getIntExtra(EKSTRA_INDEKS, 0)
        val daftar = StatusGame.daftarPekerjaan(this)
        if (indeks < 0 || indeks >= daftar.size) {
            finish()
            return
        }
        binding = ActivityPerbaikanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        val job = daftar[indeks]
        mesin = MesinPerbaikan(applicationContext, job)

        val nama = getString(R.string.format_nama_alat, job.varian, job.merek)
        val judul = getString(R.string.judul_perbaikan, nama)
        title = judul
        binding.judul.text = judul
        jadikanJudul(binding.judul)
        jadikanJudul(binding.judulLangkah)
        pasangKembaliMenu(binding.tombolKembaliMenu)
        binding.tombolDaftar.setOnClickListener {
            SoundManager.playKlik()
            finish()
        }
        binding.tombolUlang.setOnClickListener {
            SoundManager.playKlik()
            terapkan(mesin.mulaiUlang())
        }
        if (job.selesai) binding.tombolUlang.visibility = View.GONE

        // Informasi pekerjaan, semuanya berupa teks.
        val gejala = getString(job.kerusakan.gejalaRes)
        val upah = Format.rupiah(this, job.upah)
        val sb = StringBuilder(getString(R.string.info_alat, nama, gejala, upah))
        if (job.berkarat) sb.append("\n").append(getString(R.string.catatan_berkarat))
        if (job.gratisBagian) sb.append("\n").append(getString(R.string.catatan_gratis))
        else sb.append("\n").append(getString(R.string.catatan_tagih))
        binding.infoPekerjaan.text = sb.toString()

        binding.pesan.text = if (job.langkah > 0 && !job.selesai) {
            getString(R.string.pesan_lanjut, mesin.langkah[minOf(job.langkah, mesin.langkah.size - 1)].teks)
        } else {
            getString(R.string.pesan_mulai)
        }
        segarkanInfo()
        gambarLangkah()
    }

    private fun segarkanInfo() {
        val job = mesin.job
        binding.infoSaldo.text = getString(R.string.format_saldo, Format.rupiah(this, StatusGame.saldo))
        binding.infoSaldo.contentDescription = getString(R.string.cd_saldo, Format.bacaan(this, StatusGame.saldo))
        var teks = getString(R.string.info_diag_belum)
        if (job.diagnosisSelesai) {
            val d = DaftarKerusakan.cari(job.dugaanId)
            if (d != null) {
                val res = if (job.diagnosisPasti) R.string.info_diag_pasti else R.string.info_diag_dugaan
                teks = getString(res, getString(d.namaRes))
            }
        }
        binding.infoDiagnosis.text = teks
    }

    /** Membuat ulang tombol langkah yang sedang dikerjakan; langkah selesai hilang, langkah berikut muncul. */
    private fun gambarLangkah() {
        binding.kontainerLangkah.removeAllViews()
        daftarItem.clear()
        langkahTampil = -1
        val idx = mesin.job.langkah
        if (mesin.job.selesai || idx < 0 || idx >= mesin.langkah.size) return
        val ib = ItemLangkahBinding.inflate(layoutInflater, binding.kontainerLangkah, false)
        ib.tombolLangkah.setOnClickListener { klikLangkah(idx) }
        binding.kontainerLangkah.addView(ib.root)
        daftarItem.add(ib)
        langkahTampil = idx
        perbaruiLangkah()
    }

    /** Memperbarui tombol langkah tanpa membuat ulang bila langkahnya sama (fokus TalkBack tetap). */
    private fun segarkanLangkah() {
        if (langkahTampil != mesin.job.langkah) {
            gambarLangkah()
            return
        }
        perbaruiLangkah()
    }

    /** Memperbarui teks dan status tombol langkah yang sedang tampil. */
    private fun perbaruiLangkah() {
        if (daftarItem.isEmpty() || langkahTampil < 0) return
        val i = langkahTampil
        val ib = daftarItem[0]
        val l = mesin.langkah[i]
        val s = mesin.status(i)
        val halangan = if (s == 1) mesin.penghalang(i) else null
        val statusTeks = when {
            s == 2 -> getString(R.string.status_langkah_selesai)
            s == 0 -> getString(R.string.status_langkah_belum)
            halangan != null -> getString(R.string.status_langkah_blokir)
            l.jenis == JenisLangkah.BAUT && mesin.job.ketuk > 0 ->
                getString(R.string.status_baut, mesin.job.ketuk, mesin.targetKetuk(l))
            else -> getString(R.string.status_langkah_aktif)
        }
        ib.tombolLangkah.text = getString(R.string.format_langkah, l.teks, statusTeks)
        ib.tombolLangkah.contentDescription = getString(R.string.cd_format_langkah, l.teks, statusTeks)
        ib.tombolLangkah.isEnabled = (s == 1 && halangan == null)
        if (halangan != null) {
            ib.catatanLangkah.text = halangan
            ib.catatanLangkah.visibility = View.VISIBLE
        } else {
            ib.catatanLangkah.visibility = View.GONE
        }
    }

    private fun klikLangkah(i: Int) {
        if (mesin.status(i) != 1) return
        SoundManager.playKlik()
        val l = mesin.langkah[i]
        if (l.jenis == JenisLangkah.PILIH) {
            tampilPilihan(i, l)
        } else if (l.jenis == JenisLangkah.DIAGNOSIS && !mesin.job.diagnosisPasti) {
            tampilDiagnosis(i)
        } else {
            terapkan(mesin.jalankan(i))
        }
    }

    private fun labelOpsi(res: Int, syarat: Syarat?): String {
        val teks = getString(res)
        return if (syarat != null && !syarat.dimiliki()) getString(R.string.format_opsi_belum, teks) else teks
    }

    private fun tampilPilihan(i: Int, l: Langkah) {
        val label = Array(l.opsi.size) { k -> labelOpsi(l.opsi[k].labelRes, l.opsi[k].syarat) }
        AlertDialog.Builder(this)
            .setTitle(l.teks)
            .setItems(label) { _, which -> terapkan(mesin.pilih(i, l.opsi[which])) }
            .setNegativeButton(R.string.tombol_batal, null)
            .show()
    }

    private fun tampilDiagnosis(i: Int) {
        val metode = BangunLangkah.metodeDiagnosis
        val label = Array(metode.size) { k -> labelOpsi(metode[k].labelRes, metode[k].syarat) }
        AlertDialog.Builder(this)
            .setTitle(R.string.judul_pilih_diagnosis)
            .setItems(label) { _, which -> terapkan(mesin.diagnosa(i, metode[which])) }
            .setNegativeButton(R.string.tombol_batal, null)
            .show()
    }

    /** Menampilkan hasil aksi sebagai teks; status selalu ditulis (Berhasil/Gagal), bukan hanya warna. */
    private fun terapkan(hasil: Hasil) {
        var teks = hasil.pesan
        var warna = R.color.teks_utama
        if (hasil.status == StatusHasil.BERHASIL) {
            SoundManager.playBerhasil()
            teks = getString(R.string.awalan_berhasil) + " " + teks
            warna = R.color.sukses
        } else if (hasil.status == StatusHasil.GAGAL) {
            SoundManager.playGagal()
            teks = getString(R.string.awalan_gagal) + " " + teks
            warna = R.color.gagal
        }
        binding.pesan.text = teks
        binding.pesan.setTextColor(ContextCompat.getColor(this, warna))
        if (hasil.struktur) gambarLangkah() else segarkanLangkah()
        segarkanInfo()
        if (mesin.job.selesai) binding.tombolUlang.visibility = View.GONE
    }
}
