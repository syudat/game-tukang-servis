package com.game.kausar

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Dasar semua layar: menerapkan ukuran teks pilihan pemain (di atas ukuran font sistem),
 * jarak aman dari bilah sistem, judul aksesibilitas, dan tombol kembali ke menu utama.
 */
open class BaseActivity : Activity() {

    private var skalaDipakai = 1f

    override fun attachBaseContext(newBase: Context) {
        val faktor = StatusGame.faktorSkala(newBase)
        val konfigurasi = Configuration(newBase.resources.configuration)
        konfigurasi.fontScale = konfigurasi.fontScale * faktor
        super.attachBaseContext(newBase.createConfigurationContext(konfigurasi))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        StatusGame.init(this)
        SoundManager.init(applicationContext)
        skalaDipakai = StatusGame.faktorSkala(this)
    }

    override fun onResume() {
        super.onResume()
        // Bila ukuran teks diubah di Pengaturan, layar lain ikut disegarkan.
        if (StatusGame.faktorSkala(this) != skalaDipakai) recreate()
    }

    /** Android 15 menggambar layar sampai ke bawah bilah sistem; beri jarak aman. */
    protected fun terapkanInset(root: View) {
        if (Build.VERSION.SDK_INT >= 35) {
            ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val bar = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
                v.setPadding(bar.left, bar.top, bar.right, bar.bottom)
                insets
            }
        }
    }

    protected fun jadikanJudul(v: View) {
        ViewCompat.setAccessibilityHeading(v, true)
    }

    protected fun pasangKembaliMenu(tombol: Button) {
        tombol.setOnClickListener {
            SoundManager.playKlik()
            keMenuUtama()
        }
    }

    protected fun keMenuUtama() {
        val i = Intent(this, MainActivity::class.java)
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(i)
    }
}
