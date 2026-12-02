package com.game.kausar

import android.os.Bundle
import android.widget.TextView
import com.game.kausar.databinding.ActivityPeralatanBinding
import com.game.kausar.databinding.ItemKartuBinding

/** Daftar alat yang dimiliki beserta keterangan, dan persediaan suku cadang. */
class PeralatanActivity : BaseActivity() {

    private lateinit var binding: ActivityPeralatanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPeralatanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        setTitle(R.string.judul_peralatan)
        jadikanJudul(binding.judul)
        jadikanJudul(binding.judulAlat)
        jadikanJudul(binding.judulStok)
        pasangKembaliMenu(binding.tombolKembaliMenu)
    }

    override fun onResume() {
        super.onResume()
        isiDaftar()
    }

    private fun tambahKartu(kontainer: android.widget.LinearLayout, teks: String, tebalSampai: Int) {
        val kb = ItemKartuBinding.inflate(layoutInflater, kontainer, false)
        val sp = android.text.SpannableString(teks)
        if (tebalSampai > 0) {
            sp.setSpan(android.text.style.StyleSpan(android.graphics.Typeface.BOLD), 0, tebalSampai, android.text.Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        kb.teksKartu.setText(sp, TextView.BufferType.SPANNABLE)
        kb.teksKartu.contentDescription = teks.replace("\n", ". ")
        kontainer.addView(kb.root)
    }

    private fun isiDaftar() {
        binding.kontainerAlat.removeAllViews()
        binding.kontainerStok.removeAllViews()
        var jumlahAlat = 0
        var jumlahStok = 0
        for (b in Katalog.semua) {
            val nama = getString(b.namaRes)
            if (!b.habisPakai) {
                if (!StatusGame.punya(b.id)) continue
                jumlahAlat += 1
                val status = getString(if (b.bawaan) R.string.status_bawaan else R.string.status_dibeli)
                val teks = nama + "\n" + getString(R.string.format_kategori, getString(b.kategori.judulRes)) + "\n" +
                    getString(b.deskripsiRes) + "\n" + status
                tambahKartu(binding.kontainerAlat, teks, nama.length)
            } else {
                val stok = StatusGame.stok(b.id)
                if (stok <= 0) continue
                jumlahStok += 1
                val teks = nama + "\n" + getString(R.string.format_stok, stok) + "\n" + getString(b.deskripsiRes)
                tambahKartu(binding.kontainerStok, teks, nama.length)
            }
        }
        if (jumlahStok == 0) {
            tambahKartu(binding.kontainerStok, getString(R.string.stok_kosong), 0)
        }
        val ringkas = getString(R.string.format_ringkasan_alat, jumlahAlat, jumlahStok)
        binding.ringkasan.text = ringkas
        binding.ringkasan.contentDescription = ringkas
    }
}
