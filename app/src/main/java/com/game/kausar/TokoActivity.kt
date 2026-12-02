package com.game.kausar

import android.graphics.Typeface
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.StyleSpan
import com.game.kausar.databinding.ActivityTokoBinding
import com.game.kausar.databinding.ItemBarangBinding
import com.game.kausar.databinding.ItemKategoriBinding

/** Toko Peralatan: semua barang ditampilkan, termasuk yang mahal, lengkap dengan manfaatnya. */
class TokoActivity : BaseActivity() {

    private lateinit var binding: ActivityTokoBinding
    private val baris = ArrayList<Barang>()
    private val tampilan = ArrayList<ItemBarangBinding>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTokoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        terapkanInset(binding.root)
        setTitle(R.string.judul_toko)
        jadikanJudul(binding.judul)
        pasangKembaliMenu(binding.tombolKembaliMenu)
        bangunDaftar()
        segarkan()
    }

    private fun bangunDaftar() {
        for (kat in Kategori.values()) {
            val kb = ItemKategoriBinding.inflate(layoutInflater, binding.kontainer, false)
            kb.teksKategori.setText(kat.judulRes)
            jadikanJudul(kb.teksKategori)
            binding.kontainer.addView(kb.root)
            for (b in Katalog.semua) {
                if (b.kategori != kat) continue
                val ib = ItemBarangBinding.inflate(layoutInflater, binding.kontainer, false)
                ib.tombolBeli.setOnClickListener { beli(b) }
                binding.kontainer.addView(ib.root)
                baris.add(b)
                tampilan.add(ib)
            }
        }
    }

    /** Baris info barang: nama, harga, manfaat, dan status. bacaan = true untuk pembaca layar. */
    private fun susunBaris(b: Barang, bacaan: Boolean): List<String> {
        val harga = Katalog.hargaSaatIni(b)
        val uang = if (bacaan) Format.bacaan(this, harga) else Format.rupiah(this, harga)
        val daftar = ArrayList<String>()
        daftar.add(getString(b.namaRes))
        if (b.bawaan) {
            daftar.add(getString(R.string.status_bawaan))
        } else {
            daftar.add(getString(if (b.perMeter) R.string.format_harga_meter else R.string.format_harga, uang))
        }
        daftar.add(getString(b.deskripsiRes))
        if (b.habisPakai) {
            daftar.add(getString(R.string.format_stok, StatusGame.stok(b.id)))
        } else if (StatusGame.punya(b.id)) {
            daftar.add(getString(R.string.status_sudah_dimiliki))
        } else {
            daftar.add(getString(R.string.status_belum_dimiliki))
        }
        if (!StatusGame.punya(b.id) || b.habisPakai) {
            if (StatusGame.saldo < harga) daftar.add(getString(R.string.saldo_tidak_cukup))
        }
        return daftar
    }

    private fun segarkan() {
        binding.saldo.text = getString(R.string.format_saldo, Format.rupiah(this, StatusGame.saldo))
        binding.saldo.contentDescription = getString(R.string.cd_saldo, Format.bacaan(this, StatusGame.saldo))
        for (i in baris.indices) {
            val b = baris[i]
            val ib = tampilan[i]
            val teks = susunBaris(b, false).joinToString("\n")
            val sp = SpannableString(teks)
            val panjangNama = getString(b.namaRes).length
            sp.setSpan(StyleSpan(Typeface.BOLD), 0, panjangNama, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
            ib.teksInfo.text = sp
            ib.teksInfo.contentDescription = susunBaris(b, true).joinToString(". ")

            val nama = getString(b.namaRes)
            val harga = Katalog.hargaSaatIni(b)
            val sudahPunya = !b.habisPakai && StatusGame.punya(b.id)
            if (sudahPunya) {
                ib.tombolBeli.isEnabled = false
                ib.tombolBeli.setText(R.string.tombol_sudah_dimiliki)
                ib.tombolBeli.contentDescription = getString(R.string.cd_sudah_dimiliki, nama)
            } else if (StatusGame.saldo < harga) {
                ib.tombolBeli.isEnabled = false
                ib.tombolBeli.setText(R.string.tombol_beli)
                ib.tombolBeli.contentDescription = getString(R.string.cd_beli_nonaktif, nama, getString(R.string.saldo_tidak_cukup))
            } else {
                ib.tombolBeli.isEnabled = true
                ib.tombolBeli.setText(R.string.tombol_beli)
                ib.tombolBeli.contentDescription = getString(R.string.cd_beli, nama, Format.bacaan(this, harga))
            }
        }
    }

    private fun beli(b: Barang) {
        SoundManager.playKlik()
        val nama = getString(b.namaRes)
        val harga = Katalog.hargaSaatIni(b)
        when (StatusGame.beli(b)) {
            HasilBeli.SUKSES -> {
                SoundManager.playKoin()
                binding.pesan.text = getString(
                    R.string.pesan_beli_sukses, nama, Format.rupiah(this, harga), Format.rupiah(this, StatusGame.saldo)
                )
            }
            HasilBeli.SALDO_KURANG -> {
                SoundManager.playGagal()
                binding.pesan.text = getString(R.string.pesan_beli_gagal, nama)
            }
            HasilBeli.SUDAH_PUNYA -> {
                binding.pesan.text = getString(R.string.pesan_sudah_punya, nama)
            }
        }
        segarkan()
    }
}
