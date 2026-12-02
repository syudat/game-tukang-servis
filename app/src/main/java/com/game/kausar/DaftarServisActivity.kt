package com.game.kausar

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.game.kausar.databinding.ActivityDaftarServisBinding
import com.game.kausar.databinding.ItemPekerjaanBinding

/** Daftar pekerjaan servis untuk level sekarang. */
class DaftarServisActivity : BaseActivity() {

    private lateinit var binding: ActivityDaftarServisBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDaftarServisBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        setTitle(R.string.judul_daftar)
        jadikanJudul(binding.judul)
        pasangKembaliMenu(binding.tombolKembaliMenu)
    }

    override fun onResume() {
        super.onResume()
        bangunDaftar()
    }

    private fun bangunDaftar() {
        val daftar = StatusGame.daftarPekerjaan(this)
        binding.kontainer.removeAllViews()
        val selesai = StatusGame.jumlahSelesai(this)
        val info = getString(R.string.format_info_level, StatusGame.level, selesai, daftar.size)
        binding.infoLevel.text = info
        binding.infoLevel.contentDescription = info
        binding.infoSaldo.text = getString(R.string.format_saldo, Format.rupiah(this, StatusGame.saldo))
        binding.infoSaldo.contentDescription = getString(R.string.cd_saldo, Format.bacaan(this, StatusGame.saldo))
        val macet = StatusGame.macet(this)
        binding.infoMacet.visibility = if (macet) View.VISIBLE else View.GONE
        for (job in daftar) tambahItem(job, macet)
    }

    private fun tambahItem(job: Pekerjaan, macet: Boolean) {
        val ib = ItemPekerjaanBinding.inflate(layoutInflater, binding.kontainer, false)
        val nama = getString(R.string.format_nama_alat, job.varian, job.merek)
        val status = when {
            job.selesai -> getString(R.string.status_selesai)
            job.langkah > 0 || job.diagnosisSelesai -> getString(R.string.status_sedang)
            else -> getString(R.string.status_belum_dikerjakan)
        }
        val gejala = getString(job.kerusakan.gejalaRes)
        ib.tombolPekerjaan.text = getString(R.string.format_pekerjaan, job.nomor, nama, gejala, Format.rupiah(this, job.upah), status)
        ib.tombolPekerjaan.contentDescription = getString(R.string.cd_format_pekerjaan, job.nomor, nama, gejala, Format.bacaan(this, job.upah), status)

        val kurang = ArrayList<Syarat>()
        if (!job.selesai) {
            for (s in job.syaratAmbil()) if (!s.dimiliki()) kurang.add(s)
        }
        if (job.selesai) {
            ib.tombolPekerjaan.isEnabled = false
        } else if (kurang.isNotEmpty()) {
            // Alat khusus belum ada: pekerjaan belum bisa diambil, tampilkan alat yang kurang.
            ib.tombolPekerjaan.isEnabled = false
            val nama2 = kurang.joinToString(", ") { it.nama(this) }
            ib.catatan.text = getString(R.string.pesan_alat_kurang_ambil, nama2)
            ib.catatan.visibility = View.VISIBLE
        } else {
            ib.tombolPekerjaan.isEnabled = true
            ib.tombolPekerjaan.setOnClickListener {
                SoundManager.playKlik()
                val i = Intent(this, PerbaikanActivity::class.java)
                i.putExtra(PerbaikanActivity.EKSTRA_INDEKS, job.indeks)
                startActivity(i)
            }
        }
        if (macet && !job.selesai) {
            ib.tombolGanti.visibility = View.VISIBLE
            ib.tombolGanti.setOnClickListener {
                SoundManager.playKlik()
                StatusGame.gantiPekerjaan(this, job.indeks)
                bangunDaftar()
                binding.pesan.text = getString(R.string.pesan_sudah_diganti, job.nomor)
            }
        }
        binding.kontainer.addView(ib.root)
    }
}
