package com.game.kausar

import android.os.Bundle
import com.game.kausar.databinding.ActivityCaraBermainBinding

/** Penjelasan cara bermain dalam teks yang bisa dibaca TalkBack. */
class CaraBermainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityCaraBermainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        setTitle(R.string.judul_cara)
        jadikanJudul(binding.judul)
        jadikanJudul(binding.judulTujuan)
        jadikanJudul(binding.judulServis)
        jadikanJudul(binding.judulToko)
        jadikanJudul(binding.judulUang)
        jadikanJudul(binding.judulSimpan)
        jadikanJudul(binding.judulTips)
        jadikanJudul(binding.judulKredit)
        pasangKembaliMenu(binding.tombolKembaliMenu)
    }
}
