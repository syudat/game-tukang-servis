package com.game.kausar

// BERKAS INI DIBUAT OTOMATIS dari tabel data. Teks tampilan ada di strings.xml.

/** Daftar semua barang yang dijual di Toko Peralatan. */
object DataBarang {
    val semua: List<Barang> = listOf(
        Barang(Id.OBENG_STANDAR, Kategori.OBENG, R.string.barang_obeng_standar_nama, R.string.barang_obeng_standar_desk, 0, true, false, false),
        Barang(Id.OBENG_PRESISI, Kategori.OBENG, R.string.barang_obeng_presisi_nama, R.string.barang_obeng_presisi_desk, 35000, false, false, false),
        Barang(Id.OBENG_LISTRIK, Kategori.OBENG, R.string.barang_obeng_listrik_nama, R.string.barang_obeng_listrik_desk, 150000, false, false, false),
        Barang(Id.OBENG_KETOK, Kategori.OBENG, R.string.barang_obeng_ketok_nama, R.string.barang_obeng_ketok_desk, 90000, false, false, false),
        Barang(Id.OBENG_MAGNETIK, Kategori.OBENG, R.string.barang_obeng_magnetik_nama, R.string.barang_obeng_magnetik_desk, 75000, false, false, false),
        Barang(Id.SOLDER_STANDAR, Kategori.SOLDER, R.string.barang_solder_standar_nama, R.string.barang_solder_standar_desk, 0, true, false, false),
        Barang(Id.SOLDER_60W, Kategori.SOLDER, R.string.barang_solder_60w_nama, R.string.barang_solder_60w_desk, 80000, false, false, false),
        Barang(Id.SOLDER_UAP, Kategori.SOLDER, R.string.barang_solder_uap_nama, R.string.barang_solder_uap_desk, 350000, false, false, false),
        Barang(Id.TANG_BAWAAN, Kategori.TANG, R.string.barang_tang_bawaan_nama, R.string.barang_tang_bawaan_desk, 0, true, false, false),
        Barang(Id.TANG_POTONG, Kategori.TANG, R.string.barang_tang_potong_nama, R.string.barang_tang_potong_desk, 45000, false, false, false),
        Barang(Id.TANG_CUCUT, Kategori.TANG, R.string.barang_tang_cucut_nama, R.string.barang_tang_cucut_desk, 40000, false, false, false),
        Barang(Id.TANG_AMPERE, Kategori.TANG, R.string.barang_tang_ampere_nama, R.string.barang_tang_ampere_desk, 250000, false, false, false),
        Barang(Id.TESTPEN, Kategori.ALAT_UKUR, R.string.barang_testpen_nama, R.string.barang_testpen_desk, 15000, false, false, false),
        Barang(Id.MULTIMETER, Kategori.ALAT_UKUR, R.string.barang_multimeter_nama, R.string.barang_multimeter_desk, 120000, false, false, false),
        Barang(Id.KUNCI_PAS, Kategori.ALAT_KULKAS, R.string.barang_kunci_pas_nama, R.string.barang_kunci_pas_desk, 110000, false, false, false),
        Barang(Id.MANIFOLD, Kategori.ALAT_KULKAS, R.string.barang_manifold_nama, R.string.barang_manifold_desk, 300000, false, false, false),
        Barang(Id.FREON_R134A, Kategori.ALAT_KULKAS, R.string.barang_freon_r134a_nama, R.string.barang_freon_r134a_desk, 200000, false, true, false),
        Barang(Id.FREON_R32, Kategori.ALAT_KULKAS, R.string.barang_freon_r32_nama, R.string.barang_freon_r32_desk, 260000, false, true, false),
        Barang(Id.POMPA_VAKUM, Kategori.ALAT_KULKAS, R.string.barang_pompa_vakum_nama, R.string.barang_pompa_vakum_desk, 750000, false, false, false),
        Barang(Id.KAPASITOR_KIPAS, Kategori.SUKU_CADANG, R.string.barang_kapasitor_kipas_nama, R.string.barang_kapasitor_kipas_desk, 10000, false, true, false),
        Barang(Id.DINAMO_KIPAS, Kategori.SUKU_CADANG, R.string.barang_dinamo_kipas_nama, R.string.barang_dinamo_kipas_desk, 45000, false, true, false),
        Barang(Id.KABEL, Kategori.SUKU_CADANG, R.string.barang_kabel_nama, R.string.barang_kabel_desk, 5000, false, true, true),
        Barang(Id.SAKLAR, Kategori.SUKU_CADANG, R.string.barang_saklar_nama, R.string.barang_saklar_desk, 8000, false, true, false),
        Barang(Id.RELAY_KULKAS, Kategori.SUKU_CADANG, R.string.barang_relay_kulkas_nama, R.string.barang_relay_kulkas_desk, 20000, false, true, false),
        Barang(Id.THERMOSTAT_KULKAS, Kategori.SUKU_CADANG, R.string.barang_thermostat_kulkas_nama, R.string.barang_thermostat_kulkas_desk, 60000, false, true, false),
        Barang(Id.KOMPRESOR_KULKAS, Kategori.SUKU_CADANG, R.string.barang_kompresor_kulkas_nama, R.string.barang_kompresor_kulkas_desk, 450000, false, true, false),
        Barang(Id.THERMOSTAT_RC, Kategori.SUKU_CADANG, R.string.barang_thermostat_rc_nama, R.string.barang_thermostat_rc_desk, 25000, false, true, false),
        Barang(Id.ELEMEN_PEMANAS, Kategori.SUKU_CADANG, R.string.barang_elemen_pemanas_nama, R.string.barang_elemen_pemanas_desk, 35000, false, true, false),
        Barang(Id.MODUL_POWER_TV, Kategori.SUKU_CADANG, R.string.barang_modul_power_tv_nama, R.string.barang_modul_power_tv_desk, 180000, false, true, false),
        Barang(Id.BACKLIGHT_TV, Kategori.SUKU_CADANG, R.string.barang_backlight_tv_nama, R.string.barang_backlight_tv_desk, 220000, false, true, false),
        Barang(Id.BATERAI_HP, Kategori.SUKU_CADANG, R.string.barang_baterai_hp_nama, R.string.barang_baterai_hp_desk, 120000, false, true, false),
        Barang(Id.LAYAR_HP, Kategori.SUKU_CADANG, R.string.barang_layar_hp_nama, R.string.barang_layar_hp_desk, 250000, false, true, false),
        Barang(Id.PORT_HP, Kategori.SUKU_CADANG, R.string.barang_port_hp_nama, R.string.barang_port_hp_desk, 40000, false, true, false),
        Barang(Id.DINAMO_MC, Kategori.SUKU_CADANG, R.string.barang_dinamo_mc_nama, R.string.barang_dinamo_mc_desk, 150000, false, true, false),
        Barang(Id.POMPA_MC, Kategori.SUKU_CADANG, R.string.barang_pompa_mc_nama, R.string.barang_pompa_mc_desk, 90000, false, true, false),
        Barang(Id.TIMER_MC, Kategori.SUKU_CADANG, R.string.barang_timer_mc_nama, R.string.barang_timer_mc_desk, 55000, false, true, false),
        Barang(Id.KAPASITOR_AC, Kategori.SUKU_CADANG, R.string.barang_kapasitor_ac_nama, R.string.barang_kapasitor_ac_desk, 40000, false, true, false),
        Barang(Id.KOMPRESOR_AC, Kategori.SUKU_CADANG, R.string.barang_kompresor_ac_nama, R.string.barang_kompresor_ac_desk, 700000, false, true, false)
    )
}

/** Konstanta id barang. */
object Id {
    const val OBENG_STANDAR = "obeng_standar"
    const val OBENG_PRESISI = "obeng_presisi"
    const val OBENG_LISTRIK = "obeng_listrik"
    const val OBENG_KETOK = "obeng_ketok"
    const val OBENG_MAGNETIK = "obeng_magnetik"
    const val SOLDER_STANDAR = "solder_standar"
    const val SOLDER_60W = "solder_60w"
    const val SOLDER_UAP = "solder_uap"
    const val TANG_BAWAAN = "tang_bawaan"
    const val TANG_POTONG = "tang_potong"
    const val TANG_CUCUT = "tang_cucut"
    const val TANG_AMPERE = "tang_ampere"
    const val TESTPEN = "testpen"
    const val MULTIMETER = "multimeter"
    const val KUNCI_PAS = "kunci_pas"
    const val MANIFOLD = "manifold"
    const val FREON_R134A = "freon_r134a"
    const val FREON_R32 = "freon_r32"
    const val POMPA_VAKUM = "pompa_vakum"
    const val KAPASITOR_KIPAS = "kapasitor_kipas"
    const val DINAMO_KIPAS = "dinamo_kipas"
    const val KABEL = "kabel"
    const val SAKLAR = "saklar"
    const val RELAY_KULKAS = "relay_kulkas"
    const val THERMOSTAT_KULKAS = "thermostat_kulkas"
    const val KOMPRESOR_KULKAS = "kompresor_kulkas"
    const val THERMOSTAT_RC = "thermostat_rc"
    const val ELEMEN_PEMANAS = "elemen_pemanas"
    const val MODUL_POWER_TV = "modul_power_tv"
    const val BACKLIGHT_TV = "backlight_tv"
    const val BATERAI_HP = "baterai_hp"
    const val LAYAR_HP = "layar_hp"
    const val PORT_HP = "port_hp"
    const val DINAMO_MC = "dinamo_mc"
    const val POMPA_MC = "pompa_mc"
    const val TIMER_MC = "timer_mc"
    const val KAPASITOR_AC = "kapasitor_ac"
    const val KOMPRESOR_AC = "kompresor_ac"
}

