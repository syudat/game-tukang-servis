package com.game.kausar

import android.content.Intent
import android.os.Bundle
import com.game.kausar.databinding.ActivityMainBinding

/** Menu utama dengan 5 menu. */
class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        setTitle(R.string.judul_menu)
        jadikanJudul(binding.judul)

        binding.tombolMulai.setOnClickListener { buka(DaftarServisActivity::class.java) }
        binding.tombolToko.setOnClickListener { buka(TokoActivity::class.java) }
        binding.tombolPeralatan.setOnClickListener { buka(PeralatanActivity::class.java) }
        binding.tombolCara.setOnClickListener { buka(CaraBermainActivity::class.java) }
        binding.tombolPengaturan.setOnClickListener { buka(PengaturanActivity::class.java) }
        binding.tombolKeluar.setOnClickListener {
            SoundManager.playKlik()
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        segarkanStatus()
    }

    private fun buka(kelas: Class<*>) {
        SoundManager.playKlik()
        startActivity(Intent(this, kelas))
    }

    /** Menampilkan saldo, level, XP, dan jumlah pekerjaan selesai sebagai teks. */
    private fun segarkanStatus() {
        val saldo = StatusGame.saldo
        binding.saldo.text = getString(R.string.format_saldo, Format.rupiah(this, saldo))
        binding.saldo.contentDescription = getString(R.string.cd_saldo, Format.bacaan(this, saldo))
        val daftar = StatusGame.daftarPekerjaan(this)
        val teks = getString(R.string.format_ringkasan, StatusGame.level, StatusGame.xp, StatusGame.jumlahSelesai(this), daftar.size)
        binding.ringkasan.text = teks
        binding.ringkasan.contentDescription = teks
    }
}
