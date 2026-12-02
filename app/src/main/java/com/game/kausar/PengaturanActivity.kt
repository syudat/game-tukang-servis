package com.game.kausar

import android.os.Bundle
import com.game.kausar.databinding.ActivityPengaturanBinding

/** Pengaturan ukuran teks dan pilihan suara. */
class PengaturanActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityPengaturanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        setTitle(R.string.judul_pengaturan)
        jadikanJudul(binding.judul)
        jadikanJudul(binding.judulUkuran)
        jadikanJudul(binding.judulSuara)
        jadikanJudul(binding.judulKredit)
        pasangKembaliMenu(binding.tombolKembaliMenu)

        when (StatusGame.ukuranTeks) {
            0 -> binding.radioKecil.isChecked = true
            2 -> binding.radioBesar.isChecked = true
            else -> binding.radioSedang.isChecked = true
        }
        binding.cekSuara.isChecked = StatusGame.suaraAktif

        binding.grupUkuran.setOnCheckedChangeListener { _, id ->
            val indeks = when (id) {
                binding.radioKecil.id -> 0
                binding.radioBesar.id -> 2
                else -> 1
            }
            if (indeks != StatusGame.ukuranTeks) {
                SoundManager.playKlik()
                StatusGame.aturUkuranTeks(indeks)
                recreate()
            }
        }
        binding.cekSuara.setOnCheckedChangeListener { _, aktif ->
            SoundManager.playKlik()
            StatusGame.aturSuara(aktif)
        }
    }
}
