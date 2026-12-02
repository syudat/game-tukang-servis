package com.game.kausar

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

/**
 * Pengelola suara game. Memutar efek suara dari folder res/raw.
 * Dipanggil sekali dari BaseActivity.onCreate lewat init(); semua metode
 * aman dipanggil sebelum init (tidak melakukan apa-apa bila suara belum dimuat).
 */
object SoundManager {
    private var pool: SoundPool? = null
    private var idKlik = 0
    private var idBerhasil = 0
    private var idGagal = 0
    private var idUang = 0
    private var idObengPutar = 0
    private var idObengKlik = 0
    private var idNaikLevel = 0
    private var idSolder = 0
    private var idKipas = 0
    private var idKulkas = 0
    private var idHp = 0
    private var idAc = 0
    private var idTv = 0
    private var idMesinCuci = 0
    private var idRiceCooker = 0
    private var idKoin = 0

    fun init(context: Context) {
        if (pool != null) return
        val atribut = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val p = SoundPool.Builder()
            .setMaxStreams(4)
            .setAudioAttributes(atribut)
            .build()
        pool = p
        val app = context.applicationContext
        idKlik = p.load(app, R.raw.klik, 1)
        idBerhasil = p.load(app, R.raw.berhasil, 1)
        idGagal = p.load(app, R.raw.gagal, 1)
        idUang = p.load(app, R.raw.uang, 1)
        idObengPutar = p.load(app, R.raw.obeng_putar, 1)
        idObengKlik = p.load(app, R.raw.obeng_klik, 1)
        idNaikLevel = p.load(app, R.raw.naik_level, 1)
        idSolder = p.load(app, R.raw.solder, 1)
        idKipas = p.load(app, R.raw.kipas, 1)
        idKulkas = p.load(app, R.raw.kulkas, 1)
        idHp = p.load(app, R.raw.hp, 1)
        idAc = p.load(app, R.raw.ac, 1)
        idTv = p.load(app, R.raw.tv, 1)
        idMesinCuci = p.load(app, R.raw.mesin_cuci, 1)
        idRiceCooker = p.load(app, R.raw.rice_cooker, 1)
        idKoin = p.load(app, R.raw.koin, 1)
    }

    private fun mainkan(id: Int) {
        if (id == 0) return
        pool?.play(id, 1f, 1f, 1, 0, 1f)
    }

    fun playKlik() {
        mainkan(idKlik)
    }

    fun playBerhasil() {
        mainkan(idBerhasil)
    }

    fun playGagal() {
        mainkan(idGagal)
    }

    fun playUang() {
        mainkan(idUang)
    }

    /** Bunyi obeng memutar baut (tiap ketukan pada langkah baut). */
    fun playObeng() {
        mainkan(idObengPutar)
    }

    /** Bunyi klik alat saat baut terakhir terlepas. */
    fun playObengKlik() {
        mainkan(idObengKlik)
    }

    /** Fanfare saat pemain naik level. */
    fun playNaikLevel() {
        mainkan(idNaikLevel)
    }

    /** Desis solder saat langkah menyolder selesai. */
    fun playSolder() {
        mainkan(idSolder)
    }

    /** Bunyi kipas menyala saat uji nyala kipas berhasil. */
    fun playKipas() {
        mainkan(idKipas)
    }

    /** Dengung kulkas saat uji nyala kulkas berhasil. */
    fun playKulkas() {
        mainkan(idKulkas)
    }

    /** Bunyi HP menyala saat uji nyala HP berhasil. */
    fun playHp() {
        mainkan(idHp)
    }

    /** Dengung AC saat uji nyala AC berhasil. */
    fun playAc() {
        mainkan(idAc)
    }

    /** Desis statis TV saat uji nyala TV berhasil. */
    fun playTv() {
        mainkan(idTv)
    }

    /** Bunyi mesin cuci bekerja saat uji nyala mesin cuci berhasil. */
    fun playMesinCuci() {
        mainkan(idMesinCuci)
    }

    /** Bunyi bip saat uji nyala rice cooker berhasil. */
    fun playRiceCooker() {
        mainkan(idRiceCooker)
    }

    /** Bunyi koin saat pembelian di toko berhasil. */
    fun playKoin() {
        mainkan(idKoin)
    }
}
