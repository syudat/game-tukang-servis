package com.game.kausar

import android.content.Context

/** Pemformat uang: tampilan (Rp 1.000.000) dan bacaan (1 juta rupiah). */
object Format {
    fun angka(n: Int): String {
        val teks = Math.abs(n).toString()
        val sb = StringBuilder()
        val panjang = teks.length
        for (i in 0 until panjang) {
            if (i > 0 && (panjang - i) % 3 == 0) sb.append('.')
            sb.append(teks[i])
        }
        return if (n < 0) "-" + sb.toString() else sb.toString()
    }

    fun rupiah(ctx: Context, n: Int): String = ctx.getString(R.string.format_rupiah, angka(n))

    /** Bacaan untuk pembaca layar, contoh: 1 juta 250 ribu rupiah. */
    fun bacaan(ctx: Context, n: Int): String {
        if (n <= 0) return ctx.getString(R.string.format_rupiah_baca, ctx.getString(R.string.baca_nol))
        val juta = n / 1000000
        val ribu = (n % 1000000) / 1000
        val sisa = n % 1000
        val bagian = ArrayList<String>()
        if (juta > 0) bagian.add(ctx.getString(R.string.baca_juta, juta))
        if (ribu > 0) bagian.add(ctx.getString(R.string.baca_ribu, ribu))
        if (sisa > 0) bagian.add(ctx.getString(R.string.baca_sisa, sisa))
        return ctx.getString(R.string.format_rupiah_baca, bagian.joinToString(" "))
    }
}
