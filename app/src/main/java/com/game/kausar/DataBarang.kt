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
        Barang(Id.KOMPRESOR_AC, Kategori.SUKU_CADANG, R.string.barang_kompresor_ac_nama, R.string.barang_kompresor_ac_desk, 700000, false, true, false),
        Barang(Id.ELEMEN_SETRIKA, Kategori.SUKU_CADANG, R.string.barang_elemen_setrika_nama, R.string.barang_elemen_setrika_desk, 35000, false, true, false),
        Barang(Id.THERMOSTAT_SETRIKA, Kategori.SUKU_CADANG, R.string.barang_thermostat_setrika_nama, R.string.barang_thermostat_setrika_desk, 30000, false, true, false),
        Barang(Id.DINAMO_BLENDER, Kategori.SUKU_CADANG, R.string.barang_dinamo_blender_nama, R.string.barang_dinamo_blender_desk, 120000, false, true, false),
        Barang(Id.PISAU_BLENDER, Kategori.SUKU_CADANG, R.string.barang_pisau_blender_nama, R.string.barang_pisau_blender_desk, 45000, false, true, false),
        Barang(Id.ELEMEN_DISPENSER, Kategori.SUKU_CADANG, R.string.barang_elemen_dispenser_nama, R.string.barang_elemen_dispenser_desk, 40000, false, true, false),
        Barang(Id.KERAN_DISPENSER, Kategori.SUKU_CADANG, R.string.barang_keran_dispenser_nama, R.string.barang_keran_dispenser_desk, 25000, false, true, false),
        Barang(Id.MAGNETRON, Kategori.SUKU_CADANG, R.string.barang_magnetron_nama, R.string.barang_magnetron_desk, 250000, false, true, false),
        Barang(Id.SAKLAR_PINTU_MW, Kategori.SUKU_CADANG, R.string.barang_saklar_pintu_mw_nama, R.string.barang_saklar_pintu_mw_desk, 25000, false, true, false),
        Barang(Id.DINAMO_POMPA, Kategori.SUKU_CADANG, R.string.barang_dinamo_pompa_nama, R.string.barang_dinamo_pompa_desk, 200000, false, true, false),
        Barang(Id.KAPASITOR_POMPA, Kategori.SUKU_CADANG, R.string.barang_kapasitor_pompa_nama, R.string.barang_kapasitor_pompa_desk, 45000, false, true, false),
        Barang(Id.MODUL_POWER_SPEAKER, Kategori.SUKU_CADANG, R.string.barang_modul_power_speaker_nama, R.string.barang_modul_power_speaker_desk, 180000, false, true, false),
        Barang(Id.DRIVER_SPEAKER, Kategori.SUKU_CADANG, R.string.barang_driver_speaker_nama, R.string.barang_driver_speaker_desk, 150000, false, true, false),
        Barang(Id.BATERAI_LAPTOP, Kategori.SUKU_CADANG, R.string.barang_baterai_laptop_nama, R.string.barang_baterai_laptop_desk, 250000, false, true, false),
        Barang(Id.KIPAS_LAPTOP, Kategori.SUKU_CADANG, R.string.barang_kipas_laptop_nama, R.string.barang_kipas_laptop_desk, 120000, false, true, false),
        Barang(Id.LAYAR_LAPTOP, Kategori.SUKU_CADANG, R.string.barang_layar_laptop_nama, R.string.barang_layar_laptop_desk, 450000, false, true, false),
        Barang(Id.ROL_PRINTER, Kategori.SUKU_CADANG, R.string.barang_rol_printer_nama, R.string.barang_rol_printer_desk, 80000, false, true, false),
        Barang(Id.HEAD_PRINTER, Kategori.SUKU_CADANG, R.string.barang_head_printer_nama, R.string.barang_head_printer_desk, 300000, false, true, false),
        Barang(Id.ELEMEN_OVEN, Kategori.SUKU_CADANG, R.string.barang_elemen_oven_nama, R.string.barang_elemen_oven_desk, 60000, false, true, false),
        Barang(Id.THERMOSTAT_OVEN, Kategori.SUKU_CADANG, R.string.barang_thermostat_oven_nama, R.string.barang_thermostat_oven_desk, 50000, false, true, false),
        Barang(Id.DINAMO_MIXER, Kategori.SUKU_CADANG, R.string.barang_dinamo_mixer_nama, R.string.barang_dinamo_mixer_desk, 130000, false, true, false),
        Barang(Id.GIGI_MIXER, Kategori.SUKU_CADANG, R.string.barang_gigi_mixer_nama, R.string.barang_gigi_mixer_desk, 60000, false, true, false),
        Barang(Id.ELEMEN_HAIRDRYER, Kategori.SUKU_CADANG, R.string.barang_elemen_hairdryer_nama, R.string.barang_elemen_hairdryer_desk, 40000, false, true, false),
        Barang(Id.MOTOR_HAIRDRYER, Kategori.SUKU_CADANG, R.string.barang_motor_hairdryer_nama, R.string.barang_motor_hairdryer_desk, 90000, false, true, false),
        Barang(Id.MOTOR_VACUUM, Kategori.SUKU_CADANG, R.string.barang_motor_vacuum_nama, R.string.barang_motor_vacuum_desk, 180000, false, true, false),
        Barang(Id.FILTER_VACUUM, Kategori.SUKU_CADANG, R.string.barang_filter_vacuum_nama, R.string.barang_filter_vacuum_desk, 35000, false, true, false),
        Barang(Id.ELEMEN_TOASTER, Kategori.SUKU_CADANG, R.string.barang_elemen_toaster_nama, R.string.barang_elemen_toaster_desk, 45000, false, true, false),
        Barang(Id.THERMOSTAT_TOASTER, Kategori.SUKU_CADANG, R.string.barang_thermostat_toaster_nama, R.string.barang_thermostat_toaster_desk, 30000, false, true, false),
        Barang(Id.POMPA_KOPI, Kategori.SUKU_CADANG, R.string.barang_pompa_kopi_nama, R.string.barang_pompa_kopi_desk, 150000, false, true, false),
        Barang(Id.ELEMEN_KOPI, Kategori.SUKU_CADANG, R.string.barang_elemen_kopi_nama, R.string.barang_elemen_kopi_desk, 60000, false, true, false),
        Barang(Id.ELEMEN_KETEL, Kategori.SUKU_CADANG, R.string.barang_elemen_ketel_nama, R.string.barang_elemen_ketel_desk, 50000, false, true, false),
        Barang(Id.THERMOSTAT_KETEL, Kategori.SUKU_CADANG, R.string.barang_thermostat_ketel_nama, R.string.barang_thermostat_ketel_desk, 35000, false, true, false),
        Barang(Id.ELEMEN_AIRFRYER, Kategori.SUKU_CADANG, R.string.barang_elemen_airfryer_nama, R.string.barang_elemen_airfryer_desk, 55000, false, true, false),
        Barang(Id.KIPAS_AIRFRYER, Kategori.SUKU_CADANG, R.string.barang_kipas_airfryer_nama, R.string.barang_kipas_airfryer_desk, 85000, false, true, false),
        Barang(Id.DINAMO_JUICER, Kategori.SUKU_CADANG, R.string.barang_dinamo_juicer_nama, R.string.barang_dinamo_juicer_desk, 130000, false, true, false),
        Barang(Id.PISAU_JUICER, Kategori.SUKU_CADANG, R.string.barang_pisau_juicer_nama, R.string.barang_pisau_juicer_desk, 50000, false, true, false),
        Barang(Id.ELEMEN_WATERHEATER, Kategori.SUKU_CADANG, R.string.barang_elemen_waterheater_nama, R.string.barang_elemen_waterheater_desk, 90000, false, true, false),
        Barang(Id.THERMOSTAT_WATERHEATER, Kategori.SUKU_CADANG, R.string.barang_thermostat_waterheater_nama, R.string.barang_thermostat_waterheater_desk, 55000, false, true, false),
        Barang(Id.MOTOR_EXHAUST, Kategori.SUKU_CADANG, R.string.barang_motor_exhaust_nama, R.string.barang_motor_exhaust_desk, 110000, false, true, false),
        Barang(Id.BALING_EXHAUST, Kategori.SUKU_CADANG, R.string.barang_baling_exhaust_nama, R.string.barang_baling_exhaust_desk, 40000, false, true, false),
        Barang(Id.POMPA_DISHWASHER, Kategori.SUKU_CADANG, R.string.barang_pompa_dishwasher_nama, R.string.barang_pompa_dishwasher_desk, 120000, false, true, false),
        Barang(Id.ELEMEN_DISHWASHER, Kategori.SUKU_CADANG, R.string.barang_elemen_dishwasher_nama, R.string.barang_elemen_dishwasher_desk, 80000, false, true, false),
        Barang(Id.SELANG_KOMPOR, Kategori.SUKU_CADANG, R.string.barang_selang_kompor_nama, R.string.barang_selang_kompor_desk, 35000, false, true, false),
        Barang(Id.PEMANTIK_KOMPOR, Kategori.SUKU_CADANG, R.string.barang_pemantik_kompor_nama, R.string.barang_pemantik_kompor_desk, 45000, false, true, false),
        Barang(Id.BURNER_KOMPOR, Kategori.SUKU_CADANG, R.string.barang_burner_kompor_nama, R.string.barang_burner_kompor_desk, 60000, false, true, false),
        Barang(Id.FILTER_PURIFIER, Kategori.SUKU_CADANG, R.string.barang_filter_purifier_nama, R.string.barang_filter_purifier_desk, 90000, false, true, false),
        Barang(Id.KIPAS_PURIFIER, Kategori.SUKU_CADANG, R.string.barang_kipas_purifier_nama, R.string.barang_kipas_purifier_desk, 110000, false, true, false),
        Barang(Id.KOMPRESOR_FREEZER, Kategori.SUKU_CADANG, R.string.barang_kompresor_freezer_nama, R.string.barang_kompresor_freezer_desk, 450000, false, true, false),
        Barang(Id.THERMOSTAT_FREEZER, Kategori.SUKU_CADANG, R.string.barang_thermostat_freezer_nama, R.string.barang_thermostat_freezer_desk, 60000, false, true, false),
        Barang(Id.DINAMO_JAHIT, Kategori.SUKU_CADANG, R.string.barang_dinamo_jahit_nama, R.string.barang_dinamo_jahit_desk, 150000, false, true, false),
        Barang(Id.JARUM_JAHIT, Kategori.SUKU_CADANG, R.string.barang_jarum_jahit_nama, R.string.barang_jarum_jahit_desk, 15000, false, true, false),
        Barang(Id.BATERAI_CUKUR, Kategori.SUKU_CADANG, R.string.barang_baterai_cukur_nama, R.string.barang_baterai_cukur_desk, 80000, false, true, false),
        Barang(Id.PISAU_CUKUR, Kategori.SUKU_CADANG, R.string.barang_pisau_cukur_nama, R.string.barang_pisau_cukur_desk, 60000, false, true, false),
        Barang(Id.DINAMO_PLAFON, Kategori.SUKU_CADANG, R.string.barang_dinamo_plafon_nama, R.string.barang_dinamo_plafon_desk, 140000, false, true, false),
        Barang(Id.KAPASITOR_PLAFON, Kategori.SUKU_CADANG, R.string.barang_kapasitor_plafon_nama, R.string.barang_kapasitor_plafon_desk, 35000, false, true, false),
        Barang(Id.ELEMEN_HEATER, Kategori.SUKU_CADANG, R.string.barang_elemen_heater_nama, R.string.barang_elemen_heater_desk, 90000, false, true, false),
        Barang(Id.THERMOSTAT_HEATER, Kategori.SUKU_CADANG, R.string.barang_thermostat_heater_nama, R.string.barang_thermostat_heater_desk, 55000, false, true, false),
        Barang(Id.SPEAKER_RADIO, Kategori.SUKU_CADANG, R.string.barang_speaker_radio_nama, R.string.barang_speaker_radio_desk, 70000, false, true, false),
        Barang(Id.TUNER_RADIO, Kategori.SUKU_CADANG, R.string.barang_tuner_radio_nama, R.string.barang_tuner_radio_desk, 85000, false, true, false),
        Barang(Id.MOTOR_PIJAT, Kategori.SUKU_CADANG, R.string.barang_motor_pijat_nama, R.string.barang_motor_pijat_desk, 120000, false, true, false),
        Barang(Id.BATERAI_PIJAT, Kategori.SUKU_CADANG, R.string.barang_baterai_pijat_nama, R.string.barang_baterai_pijat_desk, 75000, false, true, false),
        Barang(Id.ULTRASONIK_HUMIDIFIER, Kategori.SUKU_CADANG, R.string.barang_ultrasonik_humidifier_nama, R.string.barang_ultrasonik_humidifier_desk, 100000, false, true, false),
        Barang(Id.KIPAS_HUMIDIFIER, Kategori.SUKU_CADANG, R.string.barang_kipas_humidifier_nama, R.string.barang_kipas_humidifier_desk, 60000, false, true, false),
        Barang(Id.KOMPRESOR_DEHUMIDIFIER, Kategori.SUKU_CADANG, R.string.barang_kompresor_dehumidifier_nama, R.string.barang_kompresor_dehumidifier_desk, 400000, false, true, false),
        Barang(Id.KIPAS_DEHUMIDIFIER, Kategori.SUKU_CADANG, R.string.barang_kipas_dehumidifier_nama, R.string.barang_kipas_dehumidifier_desk, 65000, false, true, false),
        Barang(Id.ELEMEN_KOMPOR_LISTRIK, Kategori.SUKU_CADANG, R.string.barang_elemen_kompor_listrik_nama, R.string.barang_elemen_kompor_listrik_desk, 100000, false, true, false),
        Barang(Id.THERMOSTAT_KOMPOR_LISTRIK, Kategori.SUKU_CADANG, R.string.barang_thermostat_kompor_listrik_nama, R.string.barang_thermostat_kompor_listrik_desk, 60000, false, true, false),
        Barang(Id.KOMPRESOR_ES, Kategori.SUKU_CADANG, R.string.barang_kompresor_es_nama, R.string.barang_kompresor_es_desk, 420000, false, true, false),
        Barang(Id.POMPA_ES, Kategori.SUKU_CADANG, R.string.barang_pompa_es_nama, R.string.barang_pompa_es_desk, 95000, false, true, false),
        Barang(Id.ELEMEN_DRYER, Kategori.SUKU_CADANG, R.string.barang_elemen_dryer_nama, R.string.barang_elemen_dryer_desk, 110000, false, true, false),
        Barang(Id.DINAMO_DRYER, Kategori.SUKU_CADANG, R.string.barang_dinamo_dryer_nama, R.string.barang_dinamo_dryer_desk, 160000, false, true, false),
        Barang(Id.BOHLAM_LAMPU, Kategori.SUKU_CADANG, R.string.barang_bohlam_lampu_nama, R.string.barang_bohlam_lampu_desk, 25000, false, true, false),
        Barang(Id.SAKLAR_LAMPU, Kategori.SUKU_CADANG, R.string.barang_saklar_lampu_nama, R.string.barang_saklar_lampu_desk, 20000, false, true, false),
        Barang(Id.MESIN_JAM, Kategori.SUKU_CADANG, R.string.barang_mesin_jam_nama, R.string.barang_mesin_jam_desk, 50000, false, true, false),
        Barang(Id.BATERAI_JAM, Kategori.SUKU_CADANG, R.string.barang_baterai_jam_nama, R.string.barang_baterai_jam_desk, 10000, false, true, false),
        Barang(Id.JARUM_JAM, Kategori.SUKU_CADANG, R.string.barang_jarum_jam_nama, R.string.barang_jarum_jam_desk, 15000, false, true, false),
        Barang(Id.LAMPU_PROYEKTOR, Kategori.SUKU_CADANG, R.string.barang_lampu_proyektor_nama, R.string.barang_lampu_proyektor_desk, 350000, false, true, false),
        Barang(Id.KIPAS_PROYEKTOR, Kategori.SUKU_CADANG, R.string.barang_kipas_proyektor_nama, R.string.barang_kipas_proyektor_desk, 90000, false, true, false),
        Barang(Id.BEL_TELEPON, Kategori.SUKU_CADANG, R.string.barang_bel_telepon_nama, R.string.barang_bel_telepon_desk, 40000, false, true, false),
        Barang(Id.TOMBOL_TELEPON, Kategori.SUKU_CADANG, R.string.barang_tombol_telepon_nama, R.string.barang_tombol_telepon_desk, 30000, false, true, false),
        Barang(Id.BATERAI_KAMERA, Kategori.SUKU_CADANG, R.string.barang_baterai_kamera_nama, R.string.barang_baterai_kamera_desk, 150000, false, true, false),
        Barang(Id.LENSA_KAMERA, Kategori.SUKU_CADANG, R.string.barang_lensa_kamera_nama, R.string.barang_lensa_kamera_desk, 500000, false, true, false),
        Barang(Id.SENSOR_KAMERA, Kategori.SUKU_CADANG, R.string.barang_sensor_kamera_nama, R.string.barang_sensor_kamera_desk, 400000, false, true, false),
        Barang(Id.ROL_FOTOCOPY, Kategori.SUKU_CADANG, R.string.barang_rol_fotocopy_nama, R.string.barang_rol_fotocopy_desk, 120000, false, true, false),
        Barang(Id.DRUM_FOTOCOPY, Kategori.SUKU_CADANG, R.string.barang_drum_fotocopy_nama, R.string.barang_drum_fotocopy_desk, 300000, false, true, false),
        Barang(Id.LAMPU_SCANNER, Kategori.SUKU_CADANG, R.string.barang_lampu_scanner_nama, R.string.barang_lampu_scanner_desk, 80000, false, true, false),
        Barang(Id.ROL_SCANNER, Kategori.SUKU_CADANG, R.string.barang_rol_scanner_nama, R.string.barang_rol_scanner_desk, 60000, false, true, false),
        Barang(Id.DINAMO_BOR, Kategori.SUKU_CADANG, R.string.barang_dinamo_bor_nama, R.string.barang_dinamo_bor_desk, 150000, false, true, false),
        Barang(Id.MATA_BOR, Kategori.SUKU_CADANG, R.string.barang_mata_bor_nama, R.string.barang_mata_bor_desk, 50000, false, true, false),
        Barang(Id.DINAMO_GERINDA, Kategori.SUKU_CADANG, R.string.barang_dinamo_gerinda_nama, R.string.barang_dinamo_gerinda_desk, 180000, false, true, false),
        Barang(Id.MATA_GERINDA, Kategori.SUKU_CADANG, R.string.barang_mata_gerinda_nama, R.string.barang_mata_gerinda_desk, 40000, false, true, false),
        Barang(Id.TRAFO_LAS, Kategori.SUKU_CADANG, R.string.barang_trafo_las_nama, R.string.barang_trafo_las_desk, 350000, false, true, false),
        Barang(Id.STANG_LAS, Kategori.SUKU_CADANG, R.string.barang_stang_las_nama, R.string.barang_stang_las_desk, 120000, false, true, false),
        Barang(Id.MOTOR_KOMPRESOR, Kategori.SUKU_CADANG, R.string.barang_motor_kompresor_nama, R.string.barang_motor_kompresor_desk, 400000, false, true, false),
        Barang(Id.KATUP_KOMPRESOR, Kategori.SUKU_CADANG, R.string.barang_katup_kompresor_nama, R.string.barang_katup_kompresor_desk, 90000, false, true, false),
        Barang(Id.MESIN_RUMPUT, Kategori.SUKU_CADANG, R.string.barang_mesin_rumput_nama, R.string.barang_mesin_rumput_desk, 500000, false, true, false),
        Barang(Id.PISAU_RUMPUT, Kategori.SUKU_CADANG, R.string.barang_pisau_rumput_nama, R.string.barang_pisau_rumput_desk, 80000, false, true, false),
        Barang(Id.ELEMEN_SLOWCOOKER, Kategori.SUKU_CADANG, R.string.barang_elemen_slowcooker_nama, R.string.barang_elemen_slowcooker_desk, 250000, false, true, false),
        Barang(Id.TERMOSTAT_SLOWCOOKER, Kategori.SUKU_CADANG, R.string.barang_termostat_slowcooker_nama, R.string.barang_termostat_slowcooker_desk, 90000, false, true, false),
        Barang(Id.MOTOR_PROCESSOR, Kategori.SUKU_CADANG, R.string.barang_motor_processor_nama, R.string.barang_motor_processor_desk, 380000, false, true, false),
        Barang(Id.PISAU_PROCESSOR, Kategori.SUKU_CADANG, R.string.barang_pisau_processor_nama, R.string.barang_pisau_processor_desk, 85000, false, true, false),
        Barang(Id.ELEMEN_GRILL, Kategori.SUKU_CADANG, R.string.barang_elemen_grill_nama, R.string.barang_elemen_grill_desk, 280000, false, true, false),
        Barang(Id.TERMOSTAT_GRILL, Kategori.SUKU_CADANG, R.string.barang_termostat_grill_nama, R.string.barang_termostat_grill_desk, 95000, false, true, false),
        Barang(Id.KATUP_PRESTO, Kategori.SUKU_CADANG, R.string.barang_katup_presto_nama, R.string.barang_katup_presto_desk, 75000, false, true, false),
        Barang(Id.KARET_PRESTO, Kategori.SUKU_CADANG, R.string.barang_karet_presto_nama, R.string.barang_karet_presto_desk, 60000, false, true, false),
        Barang(Id.MOTOR_ROTI, Kategori.SUKU_CADANG, R.string.barang_motor_roti_nama, R.string.barang_motor_roti_desk, 380000, false, true, false),
        Barang(Id.LOYANG_ROTI, Kategori.SUKU_CADANG, R.string.barang_loyang_roti_nama, R.string.barang_loyang_roti_desk, 120000, false, true, false),
        Barang(Id.MOTOR_ESKRIM, Kategori.SUKU_CADANG, R.string.barang_motor_eskrim_nama, R.string.barang_motor_eskrim_desk, 360000, false, true, false),
        Barang(Id.MANGKUK_ESKRIM, Kategori.SUKU_CADANG, R.string.barang_mangkuk_eskrim_nama, R.string.barang_mangkuk_eskrim_desk, 150000, false, true, false),
        Barang(Id.MOTOR_SIKAT, Kategori.SUKU_CADANG, R.string.barang_motor_sikat_nama, R.string.barang_motor_sikat_desk, 150000, false, true, false),
        Barang(Id.BATERAI_SIKAT, Kategori.SUKU_CADANG, R.string.barang_baterai_sikat_nama, R.string.barang_baterai_sikat_desk, 80000, false, true, false),
        Barang(Id.KEPALA_SIKAT, Kategori.SUKU_CADANG, R.string.barang_kepala_sikat_nama, R.string.barang_kepala_sikat_desk, 50000, false, true, false),
        Barang(Id.ROL_FAX, Kategori.SUKU_CADANG, R.string.barang_rol_fax_nama, R.string.barang_rol_fax_desk, 110000, false, true, false),
        Barang(Id.MODEM_FAX, Kategori.SUKU_CADANG, R.string.barang_modem_fax_nama, R.string.barang_modem_fax_desk, 200000, false, true, false),
        Barang(Id.DINAMO_GERGAJI, Kategori.SUKU_CADANG, R.string.barang_dinamo_gergaji_nama, R.string.barang_dinamo_gergaji_desk, 320000, false, true, false),
        Barang(Id.MATA_GERGAJI, Kategori.SUKU_CADANG, R.string.barang_mata_gergaji_nama, R.string.barang_mata_gergaji_desk, 95000, false, true, false),
        Barang(Id.ELEMEN_POPCORN, Kategori.SUKU_CADANG, R.string.barang_elemen_popcorn_nama, R.string.barang_elemen_popcorn_desk, 180000, false, true, false),
        Barang(Id.MOTOR_POPCORN, Kategori.SUKU_CADANG, R.string.barang_motor_popcorn_nama, R.string.barang_motor_popcorn_desk, 220000, false, true, false),
        Barang(Id.ELEMEN_WAFFLE, Kategori.SUKU_CADANG, R.string.barang_elemen_waffle_nama, R.string.barang_elemen_waffle_desk, 170000, false, true, false),
        Barang(Id.TERMOSTAT_WAFFLE, Kategori.SUKU_CADANG, R.string.barang_termostat_waffle_nama, R.string.barang_termostat_waffle_desk, 130000, false, true, false),
        Barang(Id.ELEMEN_DONAT, Kategori.SUKU_CADANG, R.string.barang_elemen_donat_nama, R.string.barang_elemen_donat_desk, 190000, false, true, false),
        Barang(Id.TERMOSTAT_DONAT, Kategori.SUKU_CADANG, R.string.barang_termostat_donat_nama, R.string.barang_termostat_donat_desk, 140000, false, true, false),
        Barang(Id.ELEMEN_SANDWICH, Kategori.SUKU_CADANG, R.string.barang_elemen_sandwich_nama, R.string.barang_elemen_sandwich_desk, 180000, false, true, false),
        Barang(Id.TERMOSTAT_SANDWICH, Kategori.SUKU_CADANG, R.string.barang_termostat_sandwich_nama, R.string.barang_termostat_sandwich_desk, 130000, false, true, false),
        Barang(Id.MOTOR_KEDELAI, Kategori.SUKU_CADANG, R.string.barang_motor_kedelai_nama, R.string.barang_motor_kedelai_desk, 220000, false, true, false),
        Barang(Id.ELEMEN_KEDELAI, Kategori.SUKU_CADANG, R.string.barang_elemen_kedelai_nama, R.string.barang_elemen_kedelai_desk, 190000, false, true, false),
        Barang(Id.ELEMEN_YOGURT, Kategori.SUKU_CADANG, R.string.barang_elemen_yogurt_nama, R.string.barang_elemen_yogurt_desk, 170000, false, true, false),
        Barang(Id.TERMOSTAT_YOGURT, Kategori.SUKU_CADANG, R.string.barang_termostat_yogurt_nama, R.string.barang_termostat_yogurt_desk, 140000, false, true, false),
        Barang(Id.PISAU_SERUT, Kategori.SUKU_CADANG, R.string.barang_pisau_serut_nama, R.string.barang_pisau_serut_desk, 120000, false, true, false),
        Barang(Id.MOTOR_SERUT, Kategori.SUKU_CADANG, R.string.barang_motor_serut_nama, R.string.barang_motor_serut_desk, 230000, false, true, false),
        Barang(Id.ELEMEN_TEH, Kategori.SUKU_CADANG, R.string.barang_elemen_teh_nama, R.string.barang_elemen_teh_desk, 180000, false, true, false),
        Barang(Id.TERMOSTAT_TEH, Kategori.SUKU_CADANG, R.string.barang_termostat_teh_nama, R.string.barang_termostat_teh_desk, 130000, false, true, false),
        Barang(Id.ELEMEN_COKELAT, Kategori.SUKU_CADANG, R.string.barang_elemen_cokelat_nama, R.string.barang_elemen_cokelat_desk, 190000, false, true, false),
        Barang(Id.MOTOR_COKELAT, Kategori.SUKU_CADANG, R.string.barang_motor_cokelat_nama, R.string.barang_motor_cokelat_desk, 210000, false, true, false),
        Barang(Id.KOMPRESOR_ESBATU, Kategori.SUKU_CADANG, R.string.barang_kompresor_esbatu_nama, R.string.barang_kompresor_esbatu_desk, 190000, false, true, false),
        Barang(Id.KIPAS_ESBATU, Kategori.SUKU_CADANG, R.string.barang_kipas_esbatu_nama, R.string.barang_kipas_esbatu_desk, 160000, false, true, false),
        Barang(Id.MOTOR_SMOOTHIE, Kategori.SUKU_CADANG, R.string.barang_motor_smoothie_nama, R.string.barang_motor_smoothie_desk, 190000, false, true, false),
        Barang(Id.KAPASITOR_SMOOTHIE, Kategori.SUKU_CADANG, R.string.barang_kapasitor_smoothie_nama, R.string.barang_kapasitor_smoothie_desk, 160000, false, true, false),
        Barang(Id.MOTOR_MILKSHAKE, Kategori.SUKU_CADANG, R.string.barang_motor_milkshake_nama, R.string.barang_motor_milkshake_desk, 200000, false, true, false),
        Barang(Id.KAPASITOR_MILKSHAKE, Kategori.SUKU_CADANG, R.string.barang_kapasitor_milkshake_nama, R.string.barang_kapasitor_milkshake_desk, 160000, false, true, false),
        Barang(Id.MATA_PAGAR, Kategori.SUKU_CADANG, R.string.barang_mata_pagar_nama, R.string.barang_mata_pagar_desk, 200000, false, true, false),
        Barang(Id.MOTOR_PAGAR, Kategori.SUKU_CADANG, R.string.barang_motor_pagar_nama, R.string.barang_motor_pagar_desk, 160000, false, true, false),
        Barang(Id.POMPA_SEMPROT, Kategori.SUKU_CADANG, R.string.barang_pompa_semprot_nama, R.string.barang_pompa_semprot_desk, 200000, false, true, false),
        Barang(Id.SELANG_SEMPROT, Kategori.SUKU_CADANG, R.string.barang_selang_semprot_nama, R.string.barang_selang_semprot_desk, 160000, false, true, false),
        Barang(Id.MOTOR_DAUN, Kategori.SUKU_CADANG, R.string.barang_motor_daun_nama, R.string.barang_motor_daun_desk, 200000, false, true, false),
        Barang(Id.BALING_DAUN, Kategori.SUKU_CADANG, R.string.barang_baling_daun_nama, R.string.barang_baling_daun_desk, 160000, false, true, false),
        Barang(Id.MATA_KAYU, Kategori.SUKU_CADANG, R.string.barang_mata_kayu_nama, R.string.barang_mata_kayu_desk, 200000, false, true, false),
        Barang(Id.MOTOR_KAYU, Kategori.SUKU_CADANG, R.string.barang_motor_kayu_nama, R.string.barang_motor_kayu_desk, 170000, false, true, false),
        Barang(Id.MOTOR_AMPLAS, Kategori.SUKU_CADANG, R.string.barang_motor_amplas_nama, R.string.barang_motor_amplas_desk, 200000, false, true, false),
        Barang(Id.KAPASITOR_AMPLAS, Kategori.SUKU_CADANG, R.string.barang_kapasitor_amplas_nama, R.string.barang_kapasitor_amplas_desk, 170000, false, true, false),
        Barang(Id.MATA_KERAMIK, Kategori.SUKU_CADANG, R.string.barang_mata_keramik_nama, R.string.barang_mata_keramik_desk, 210000, false, true, false),
        Barang(Id.MOTOR_KERAMIK, Kategori.SUKU_CADANG, R.string.barang_motor_keramik_nama, R.string.barang_motor_keramik_desk, 170000, false, true, false),
        Barang(Id.MATA_BESI, Kategori.SUKU_CADANG, R.string.barang_mata_besi_nama, R.string.barang_mata_besi_desk, 210000, false, true, false),
        Barang(Id.MOTOR_BESI, Kategori.SUKU_CADANG, R.string.barang_motor_besi_nama, R.string.barang_motor_besi_desk, 170000, false, true, false),
        Barang(Id.MATA_KACA, Kategori.SUKU_CADANG, R.string.barang_mata_kaca_nama, R.string.barang_mata_kaca_desk, 210000, false, true, false),
        Barang(Id.MOTOR_KACA, Kategori.SUKU_CADANG, R.string.barang_motor_kaca_nama, R.string.barang_motor_kaca_desk, 170000, false, true, false),
        Barang(Id.MATA_PIPA, Kategori.SUKU_CADANG, R.string.barang_mata_pipa_nama, R.string.barang_mata_pipa_desk, 210000, false, true, false),
        Barang(Id.MOTOR_PIPA, Kategori.SUKU_CADANG, R.string.barang_motor_pipa_nama, R.string.barang_motor_pipa_desk, 170000, false, true, false),
        Barang(Id.MOTOR_PEL, Kategori.SUKU_CADANG, R.string.barang_motor_pel_nama, R.string.barang_motor_pel_desk, 210000, false, true, false),
        Barang(Id.KAPASITOR_PEL, Kategori.SUKU_CADANG, R.string.barang_kapasitor_pel_nama, R.string.barang_kapasitor_pel_desk, 170000, false, true, false),
        Barang(Id.POMPA_KARPET, Kategori.SUKU_CADANG, R.string.barang_pompa_karpet_nama, R.string.barang_pompa_karpet_desk, 210000, false, true, false),
        Barang(Id.SELANG_KARPET, Kategori.SUKU_CADANG, R.string.barang_selang_karpet_nama, R.string.barang_selang_karpet_desk, 180000, false, true, false),
        Barang(Id.ELEMEN_UAP, Kategori.SUKU_CADANG, R.string.barang_elemen_uap_nama, R.string.barang_elemen_uap_desk, 220000, false, true, false),
        Barang(Id.TERMOSTAT_UAP, Kategori.SUKU_CADANG, R.string.barang_termostat_uap_nama, R.string.barang_termostat_uap_desk, 180000, false, true, false),
        Barang(Id.BATERAI_TIMBANGAN, Kategori.SUKU_CADANG, R.string.barang_baterai_timbangan_nama, R.string.barang_baterai_timbangan_desk, 90000, false, true, false),
        Barang(Id.TOMBOL_TIMBANGAN, Kategori.SUKU_CADANG, R.string.barang_tombol_timbangan_nama, R.string.barang_tombol_timbangan_desk, 70000, false, true, false),
        Barang(Id.BATERAI_SENTER, Kategori.SUKU_CADANG, R.string.barang_baterai_senter_nama, R.string.barang_baterai_senter_desk, 90000, false, true, false),
        Barang(Id.TOMBOL_SENTER, Kategori.SUKU_CADANG, R.string.barang_tombol_senter_nama, R.string.barang_tombol_senter_desk, 70000, false, true, false),
        Barang(Id.BATERAI_WEKER, Kategori.SUKU_CADANG, R.string.barang_baterai_weker_nama, R.string.barang_baterai_weker_desk, 90000, false, true, false),
        Barang(Id.TOMBOL_WEKER, Kategori.SUKU_CADANG, R.string.barang_tombol_weker_nama, R.string.barang_tombol_weker_desk, 70000, false, true, false),
        Barang(Id.BATERAI_KIPAS_MINI, Kategori.SUKU_CADANG, R.string.barang_baterai_kipas_mini_nama, R.string.barang_baterai_kipas_mini_desk, 100000, false, true, false),
        Barang(Id.TOMBOL_KIPAS_MINI, Kategori.SUKU_CADANG, R.string.barang_tombol_kipas_mini_nama, R.string.barang_tombol_kipas_mini_desk, 70000, false, true, false),
        Barang(Id.BATERAI_RADIO_SAKU, Kategori.SUKU_CADANG, R.string.barang_baterai_radio_saku_nama, R.string.barang_baterai_radio_saku_desk, 100000, false, true, false),
        Barang(Id.TOMBOL_RADIO_SAKU, Kategori.SUKU_CADANG, R.string.barang_tombol_radio_saku_nama, R.string.barang_tombol_radio_saku_desk, 80000, false, true, false),
        Barang(Id.MOTOR_DAGING, Kategori.SUKU_CADANG, R.string.barang_motor_daging_nama, R.string.barang_motor_daging_desk, 220000, false, true, false),
        Barang(Id.KAPASITOR_DAGING, Kategori.SUKU_CADANG, R.string.barang_kapasitor_daging_nama, R.string.barang_kapasitor_daging_desk, 180000, false, true, false),
        Barang(Id.MOTOR_GILING_KOPI, Kategori.SUKU_CADANG, R.string.barang_motor_giling_kopi_nama, R.string.barang_motor_giling_kopi_desk, 220000, false, true, false),
        Barang(Id.KAPASITOR_GILING_KOPI, Kategori.SUKU_CADANG, R.string.barang_kapasitor_giling_kopi_nama, R.string.barang_kapasitor_giling_kopi_desk, 180000, false, true, false),
        Barang(Id.MOTOR_PASTA, Kategori.SUKU_CADANG, R.string.barang_motor_pasta_nama, R.string.barang_motor_pasta_desk, 220000, false, true, false),
        Barang(Id.KAPASITOR_PASTA, Kategori.SUKU_CADANG, R.string.barang_kapasitor_pasta_nama, R.string.barang_kapasitor_pasta_desk, 180000, false, true, false),
        Barang(Id.ELEMEN_INDUKSI, Kategori.SUKU_CADANG, R.string.barang_elemen_induksi_nama, R.string.barang_elemen_induksi_desk, 220000, false, true, false),
        Barang(Id.TERMOSTAT_INDUKSI, Kategori.SUKU_CADANG, R.string.barang_termostat_induksi_nama, R.string.barang_termostat_induksi_desk, 180000, false, true, false),
        Barang(Id.MATA_SAYUR, Kategori.SUKU_CADANG, R.string.barang_mata_sayur_nama, R.string.barang_mata_sayur_desk, 220000, false, true, false),
        Barang(Id.MOTOR_SAYUR, Kategori.SUKU_CADANG, R.string.barang_motor_sayur_nama, R.string.barang_motor_sayur_desk, 180000, false, true, false),
        Barang(Id.MOTOR_KENTANG, Kategori.SUKU_CADANG, R.string.barang_motor_kentang_nama, R.string.barang_motor_kentang_desk, 230000, false, true, false),
        Barang(Id.KAPASITOR_KENTANG, Kategori.SUKU_CADANG, R.string.barang_kapasitor_kentang_nama, R.string.barang_kapasitor_kentang_desk, 190000, false, true, false),
        Barang(Id.ELEMEN_SATE, Kategori.SUKU_CADANG, R.string.barang_elemen_sate_nama, R.string.barang_elemen_sate_desk, 230000, false, true, false),
        Barang(Id.TERMOSTAT_SATE, Kategori.SUKU_CADANG, R.string.barang_termostat_sate_nama, R.string.barang_termostat_sate_desk, 190000, false, true, false),
        Barang(Id.ELEMEN_PIRING, Kategori.SUKU_CADANG, R.string.barang_elemen_piring_nama, R.string.barang_elemen_piring_desk, 230000, false, true, false),
        Barang(Id.TERMOSTAT_PIRING, Kategori.SUKU_CADANG, R.string.barang_termostat_piring_nama, R.string.barang_termostat_piring_desk, 190000, false, true, false),
        Barang(Id.ELEMEN_STERIL, Kategori.SUKU_CADANG, R.string.barang_elemen_steril_nama, R.string.barang_elemen_steril_desk, 230000, false, true, false),
        Barang(Id.TERMOSTAT_STERIL, Kategori.SUKU_CADANG, R.string.barang_termostat_steril_nama, R.string.barang_termostat_steril_desk, 190000, false, true, false),
        Barang(Id.ELEMEN_GORENG, Kategori.SUKU_CADANG, R.string.barang_elemen_goreng_nama, R.string.barang_elemen_goreng_desk, 230000, false, true, false),
        Barang(Id.TERMOSTAT_GORENG, Kategori.SUKU_CADANG, R.string.barang_termostat_goreng_nama, R.string.barang_termostat_goreng_desk, 190000, false, true, false),
        Barang(Id.ELEMEN_KUE, Kategori.SUKU_CADANG, R.string.barang_elemen_kue_nama, R.string.barang_elemen_kue_desk, 230000, false, true, false),
        Barang(Id.TERMOSTAT_KUE, Kategori.SUKU_CADANG, R.string.barang_termostat_kue_nama, R.string.barang_termostat_kue_desk, 190000, false, true, false),
        Barang(Id.MATA_BUBUT, Kategori.SUKU_CADANG, R.string.barang_mata_bubut_nama, R.string.barang_mata_bubut_desk, 230000, false, true, false),
        Barang(Id.MOTOR_BUBUT, Kategori.SUKU_CADANG, R.string.barang_motor_bubut_nama, R.string.barang_motor_bubut_desk, 190000, false, true, false),
        Barang(Id.MATA_FRAIS, Kategori.SUKU_CADANG, R.string.barang_mata_frais_nama, R.string.barang_mata_frais_desk, 240000, false, true, false),
        Barang(Id.MOTOR_FRAIS, Kategori.SUKU_CADANG, R.string.barang_motor_frais_nama, R.string.barang_motor_frais_desk, 200000, false, true, false),
        Barang(Id.MATA_PLASMA, Kategori.SUKU_CADANG, R.string.barang_mata_plasma_nama, R.string.barang_mata_plasma_desk, 240000, false, true, false),
        Barang(Id.MOTOR_PLASMA, Kategori.SUKU_CADANG, R.string.barang_motor_plasma_nama, R.string.barang_motor_plasma_desk, 200000, false, true, false),
        Barang(Id.MOTOR_POLES, Kategori.SUKU_CADANG, R.string.barang_motor_poles_nama, R.string.barang_motor_poles_desk, 240000, false, true, false),
        Barang(Id.KAPASITOR_POLES, Kategori.SUKU_CADANG, R.string.barang_kapasitor_poles_nama, R.string.barang_kapasitor_poles_desk, 200000, false, true, false),
        Barang(Id.MATA_PITA, Kategori.SUKU_CADANG, R.string.barang_mata_pita_nama, R.string.barang_mata_pita_desk, 240000, false, true, false),
        Barang(Id.MOTOR_PITA, Kategori.SUKU_CADANG, R.string.barang_motor_pita_nama, R.string.barang_motor_pita_desk, 200000, false, true, false),
        Barang(Id.MATA_PLANER, Kategori.SUKU_CADANG, R.string.barang_mata_planer_nama, R.string.barang_mata_planer_desk, 240000, false, true, false),
        Barang(Id.MOTOR_PLANER, Kategori.SUKU_CADANG, R.string.barang_motor_planer_nama, R.string.barang_motor_planer_desk, 200000, false, true, false),
        Barang(Id.MATA_ROUTER, Kategori.SUKU_CADANG, R.string.barang_mata_router_nama, R.string.barang_mata_router_desk, 240000, false, true, false),
        Barang(Id.MOTOR_ROUTER, Kategori.SUKU_CADANG, R.string.barang_motor_router_nama, R.string.barang_motor_router_desk, 200000, false, true, false),
        Barang(Id.POMPA_CAT, Kategori.SUKU_CADANG, R.string.barang_pompa_cat_nama, R.string.barang_pompa_cat_desk, 250000, false, true, false),
        Barang(Id.SELANG_CAT, Kategori.SUKU_CADANG, R.string.barang_selang_cat_nama, R.string.barang_selang_cat_desk, 200000, false, true, false),
        Barang(Id.POMPA_DONGKRAK, Kategori.SUKU_CADANG, R.string.barang_pompa_dongkrak_nama, R.string.barang_pompa_dongkrak_desk, 250000, false, true, false),
        Barang(Id.SELANG_DONGKRAK, Kategori.SUKU_CADANG, R.string.barang_selang_dongkrak_nama, R.string.barang_selang_dongkrak_desk, 210000, false, true, false),
        Barang(Id.POMPA_PRESS, Kategori.SUKU_CADANG, R.string.barang_pompa_press_nama, R.string.barang_pompa_press_desk, 250000, false, true, false),
        Barang(Id.SELANG_PRESS, Kategori.SUKU_CADANG, R.string.barang_selang_press_nama, R.string.barang_selang_press_desk, 210000, false, true, false),
        Barang(Id.MOTOR_AUGER, Kategori.SUKU_CADANG, R.string.barang_motor_auger_nama, R.string.barang_motor_auger_desk, 250000, false, true, false),
        Barang(Id.KAPASITOR_AUGER, Kategori.SUKU_CADANG, R.string.barang_kapasitor_auger_nama, R.string.barang_kapasitor_auger_desk, 210000, false, true, false),
        Barang(Id.MATA_RANTAI, Kategori.SUKU_CADANG, R.string.barang_mata_rantai_nama, R.string.barang_mata_rantai_desk, 250000, false, true, false),
        Barang(Id.MOTOR_RANTAI, Kategori.SUKU_CADANG, R.string.barang_motor_rantai_nama, R.string.barang_motor_rantai_desk, 210000, false, true, false),
        Barang(Id.MATA_BETON, Kategori.SUKU_CADANG, R.string.barang_mata_beton_nama, R.string.barang_mata_beton_desk, 250000, false, true, false),
        Barang(Id.MOTOR_BETON, Kategori.SUKU_CADANG, R.string.barang_motor_beton_nama, R.string.barang_motor_beton_desk, 210000, false, true, false),
        Barang(Id.MODUL_LASER, Kategori.SUKU_CADANG, R.string.barang_modul_laser_nama, R.string.barang_modul_laser_desk, 260000, false, true, false),
        Barang(Id.BATERAI_LASER, Kategori.SUKU_CADANG, R.string.barang_baterai_laser_nama, R.string.barang_baterai_laser_desk, 210000, false, true, false),
        Barang(Id.POMPA_BENGKOK, Kategori.SUKU_CADANG, R.string.barang_pompa_bengkok_nama, R.string.barang_pompa_bengkok_desk, 260000, false, true, false),
        Barang(Id.SELANG_BENGKOK, Kategori.SUKU_CADANG, R.string.barang_selang_bengkok_nama, R.string.barang_selang_bengkok_desk, 210000, false, true, false),
        Barang(Id.MOTOR_MAGNET, Kategori.SUKU_CADANG, R.string.barang_motor_magnet_nama, R.string.barang_motor_magnet_desk, 260000, false, true, false),
        Barang(Id.KAPASITOR_MAGNET, Kategori.SUKU_CADANG, R.string.barang_kapasitor_magnet_nama, R.string.barang_kapasitor_magnet_desk, 220000, false, true, false),
        Barang(Id.POMPA_SIRAM, Kategori.SUKU_CADANG, R.string.barang_pompa_siram_nama, R.string.barang_pompa_siram_desk, 260000, false, true, false),
        Barang(Id.SELANG_SIRAM, Kategori.SUKU_CADANG, R.string.barang_selang_siram_nama, R.string.barang_selang_siram_desk, 220000, false, true, false),
        Barang(Id.MATA_RANTING, Kategori.SUKU_CADANG, R.string.barang_mata_ranting_nama, R.string.barang_mata_ranting_desk, 260000, false, true, false),
        Barang(Id.MOTOR_RANTING, Kategori.SUKU_CADANG, R.string.barang_motor_ranting_nama, R.string.barang_motor_ranting_desk, 220000, false, true, false),
        Barang(Id.MATA_CACAH, Kategori.SUKU_CADANG, R.string.barang_mata_cacah_nama, R.string.barang_mata_cacah_desk, 260000, false, true, false),
        Barang(Id.MOTOR_CACAH, Kategori.SUKU_CADANG, R.string.barang_motor_cacah_nama, R.string.barang_motor_cacah_desk, 220000, false, true, false),
        Barang(Id.MOTOR_TRAKTOR, Kategori.SUKU_CADANG, R.string.barang_motor_traktor_nama, R.string.barang_motor_traktor_desk, 270000, false, true, false),
        Barang(Id.KAPASITOR_TRAKTOR, Kategori.SUKU_CADANG, R.string.barang_kapasitor_traktor_nama, R.string.barang_kapasitor_traktor_desk, 220000, false, true, false),
        Barang(Id.POMPA_SOFA, Kategori.SUKU_CADANG, R.string.barang_pompa_sofa_nama, R.string.barang_pompa_sofa_desk, 270000, false, true, false),
        Barang(Id.SELANG_SOFA, Kategori.SUKU_CADANG, R.string.barang_selang_sofa_nama, R.string.barang_selang_sofa_desk, 220000, false, true, false),
        Barang(Id.MODUL_JENDELA, Kategori.SUKU_CADANG, R.string.barang_modul_jendela_nama, R.string.barang_modul_jendela_desk, 270000, false, true, false),
        Barang(Id.BATERAI_JENDELA, Kategori.SUKU_CADANG, R.string.barang_baterai_jendela_nama, R.string.barang_baterai_jendela_desk, 220000, false, true, false),
        Barang(Id.MODUL_ROBOT, Kategori.SUKU_CADANG, R.string.barang_modul_robot_nama, R.string.barang_modul_robot_desk, 270000, false, true, false),
        Barang(Id.BATERAI_ROBOT, Kategori.SUKU_CADANG, R.string.barang_baterai_robot_nama, R.string.barang_baterai_robot_desk, 220000, false, true, false),
        Barang(Id.ELEMEN_TANGAN, Kategori.SUKU_CADANG, R.string.barang_elemen_tangan_nama, R.string.barang_elemen_tangan_desk, 270000, false, true, false),
        Barang(Id.TERMOSTAT_TANGAN, Kategori.SUKU_CADANG, R.string.barang_termostat_tangan_nama, R.string.barang_termostat_tangan_desk, 230000, false, true, false),
        Barang(Id.MOTOR_SEPATU, Kategori.SUKU_CADANG, R.string.barang_motor_sepatu_nama, R.string.barang_motor_sepatu_desk, 270000, false, true, false),
        Barang(Id.KAPASITOR_SEPATU, Kategori.SUKU_CADANG, R.string.barang_kapasitor_sepatu_nama, R.string.barang_kapasitor_sepatu_desk, 230000, false, true, false),
        Barang(Id.MODUL_KONSOL, Kategori.SUKU_CADANG, R.string.barang_modul_konsol_nama, R.string.barang_modul_konsol_desk, 270000, false, true, false),
        Barang(Id.TOMBOL_KONSOL, Kategori.SUKU_CADANG, R.string.barang_tombol_konsol_nama, R.string.barang_tombol_konsol_desk, 230000, false, true, false),
        Barang(Id.MODUL_TABLET, Kategori.SUKU_CADANG, R.string.barang_modul_tablet_nama, R.string.barang_modul_tablet_desk, 280000, false, true, false),
        Barang(Id.BATERAI_TABLET, Kategori.SUKU_CADANG, R.string.barang_baterai_tablet_nama, R.string.barang_baterai_tablet_desk, 230000, false, true, false),
        Barang(Id.MODUL_JAM_TANGAN, Kategori.SUKU_CADANG, R.string.barang_modul_jam_tangan_nama, R.string.barang_modul_jam_tangan_desk, 280000, false, true, false),
        Barang(Id.BATERAI_JAM_TANGAN, Kategori.SUKU_CADANG, R.string.barang_baterai_jam_tangan_nama, R.string.barang_baterai_jam_tangan_desk, 230000, false, true, false),
        Barang(Id.MODUL_DRONE, Kategori.SUKU_CADANG, R.string.barang_modul_drone_nama, R.string.barang_modul_drone_desk, 280000, false, true, false),
        Barang(Id.BATERAI_DRONE, Kategori.SUKU_CADANG, R.string.barang_baterai_drone_nama, R.string.barang_baterai_drone_desk, 230000, false, true, false),
        Barang(Id.MODUL_CCTV, Kategori.SUKU_CADANG, R.string.barang_modul_cctv_nama, R.string.barang_modul_cctv_desk, 280000, false, true, false),
        Barang(Id.LENSA_CCTV, Kategori.SUKU_CADANG, R.string.barang_lensa_cctv_nama, R.string.barang_lensa_cctv_desk, 230000, false, true, false),
        Barang(Id.MODUL_MONITOR, Kategori.SUKU_CADANG, R.string.barang_modul_monitor_nama, R.string.barang_modul_monitor_desk, 280000, false, true, false),
        Barang(Id.LAYAR_MONITOR, Kategori.SUKU_CADANG, R.string.barang_layar_monitor_nama, R.string.barang_layar_monitor_desk, 240000, false, true, false),
        Barang(Id.MODUL_KEYBOARD, Kategori.SUKU_CADANG, R.string.barang_modul_keyboard_nama, R.string.barang_modul_keyboard_desk, 280000, false, true, false),
        Barang(Id.TOMBOL_KEYBOARD, Kategori.SUKU_CADANG, R.string.barang_tombol_keyboard_nama, R.string.barang_tombol_keyboard_desk, 240000, false, true, false),
        Barang(Id.MODUL_HEADPHONE, Kategori.SUKU_CADANG, R.string.barang_modul_headphone_nama, R.string.barang_modul_headphone_desk, 290000, false, true, false),
        Barang(Id.BATERAI_HEADPHONE, Kategori.SUKU_CADANG, R.string.barang_baterai_headphone_nama, R.string.barang_baterai_headphone_desk, 240000, false, true, false),
        Barang(Id.MODUL_POWERBANK, Kategori.SUKU_CADANG, R.string.barang_modul_powerbank_nama, R.string.barang_modul_powerbank_desk, 290000, false, true, false),
        Barang(Id.BATERAI_POWERBANK, Kategori.SUKU_CADANG, R.string.barang_baterai_powerbank_nama, R.string.barang_baterai_powerbank_desk, 240000, false, true, false),
        Barang(Id.MODUL_CHARGER, Kategori.SUKU_CADANG, R.string.barang_modul_charger_nama, R.string.barang_modul_charger_desk, 290000, false, true, false),
        Barang(Id.PORT_CHARGER, Kategori.SUKU_CADANG, R.string.barang_port_charger_nama, R.string.barang_port_charger_desk, 240000, false, true, false),
        Barang(Id.MODUL_KASIR, Kategori.SUKU_CADANG, R.string.barang_modul_kasir_nama, R.string.barang_modul_kasir_desk, 290000, false, true, false),
        Barang(Id.LACI_KASIR, Kategori.SUKU_CADANG, R.string.barang_laci_kasir_nama, R.string.barang_laci_kasir_desk, 240000, false, true, false),
        Barang(Id.MODUL_UANG, Kategori.SUKU_CADANG, R.string.barang_modul_uang_nama, R.string.barang_modul_uang_desk, 290000, false, true, false),
        Barang(Id.ROL_UANG, Kategori.SUKU_CADANG, R.string.barang_rol_uang_nama, R.string.barang_rol_uang_desk, 240000, false, true, false),
        Barang(Id.MODUL_ABSENSI, Kategori.SUKU_CADANG, R.string.barang_modul_absensi_nama, R.string.barang_modul_absensi_desk, 290000, false, true, false),
        Barang(Id.SENSOR_ABSENSI, Kategori.SUKU_CADANG, R.string.barang_sensor_absensi_nama, R.string.barang_sensor_absensi_desk, 250000, false, true, false),
        Barang(Id.ELEMEN_LAMINASI, Kategori.SUKU_CADANG, R.string.barang_elemen_laminasi_nama, R.string.barang_elemen_laminasi_desk, 300000, false, true, false),
        Barang(Id.TERMOSTAT_LAMINASI, Kategori.SUKU_CADANG, R.string.barang_termostat_laminasi_nama, R.string.barang_termostat_laminasi_desk, 250000, false, true, false),
        Barang(Id.MOTOR_JILID, Kategori.SUKU_CADANG, R.string.barang_motor_jilid_nama, R.string.barang_motor_jilid_desk, 300000, false, true, false),
        Barang(Id.KAPASITOR_JILID, Kategori.SUKU_CADANG, R.string.barang_kapasitor_jilid_nama, R.string.barang_kapasitor_jilid_desk, 250000, false, true, false),
        Barang(Id.MATA_SHREDDER, Kategori.SUKU_CADANG, R.string.barang_mata_shredder_nama, R.string.barang_mata_shredder_desk, 300000, false, true, false),
        Barang(Id.MOTOR_SHREDDER, Kategori.SUKU_CADANG, R.string.barang_motor_shredder_nama, R.string.barang_motor_shredder_desk, 250000, false, true, false),
        Barang(Id.MODUL_DVD, Kategori.SUKU_CADANG, R.string.barang_modul_dvd_nama, R.string.barang_modul_dvd_desk, 300000, false, true, false),
        Barang(Id.LENSA_DVD, Kategori.SUKU_CADANG, R.string.barang_lensa_dvd_nama, R.string.barang_lensa_dvd_desk, 250000, false, true, false),
        Barang(Id.MODUL_DECODER, Kategori.SUKU_CADANG, R.string.barang_modul_decoder_nama, R.string.barang_modul_decoder_desk, 300000, false, true, false),
        Barang(Id.PORT_DECODER, Kategori.SUKU_CADANG, R.string.barang_port_decoder_nama, R.string.barang_port_decoder_desk, 250000, false, true, false),
        Barang(Id.MODUL_ANTENA, Kategori.SUKU_CADANG, R.string.barang_modul_antena_nama, R.string.barang_modul_antena_desk, 300000, false, true, false),
        Barang(Id.KABEL_ANTENA, Kategori.SUKU_CADANG, R.string.barang_kabel_antena_nama, R.string.barang_kabel_antena_desk, 250000, false, true, false),
        Barang(Id.MODUL_MIKROFON, Kategori.SUKU_CADANG, R.string.barang_modul_mikrofon_nama, R.string.barang_modul_mikrofon_desk, 310000, false, true, false),
        Barang(Id.TOMBOL_MIKROFON, Kategori.SUKU_CADANG, R.string.barang_tombol_mikrofon_nama, R.string.barang_tombol_mikrofon_desk, 260000, false, true, false),
        Barang(Id.MODUL_MIXER_AUDIO, Kategori.SUKU_CADANG, R.string.barang_modul_mixer_audio_nama, R.string.barang_modul_mixer_audio_desk, 310000, false, true, false),
        Barang(Id.TOMBOL_MIXER_AUDIO, Kategori.SUKU_CADANG, R.string.barang_tombol_mixer_audio_nama, R.string.barang_tombol_mixer_audio_desk, 260000, false, true, false),
        Barang(Id.MODUL_AMPLI, Kategori.SUKU_CADANG, R.string.barang_modul_ampli_nama, R.string.barang_modul_ampli_desk, 310000, false, true, false),
        Barang(Id.TOMBOL_AMPLI, Kategori.SUKU_CADANG, R.string.barang_tombol_ampli_nama, R.string.barang_tombol_ampli_desk, 260000, false, true, false),
        Barang(Id.MODUL_KARAOKE, Kategori.SUKU_CADANG, R.string.barang_modul_karaoke_nama, R.string.barang_modul_karaoke_desk, 310000, false, true, false),
        Barang(Id.LAYAR_KARAOKE, Kategori.SUKU_CADANG, R.string.barang_layar_karaoke_nama, R.string.barang_layar_karaoke_desk, 260000, false, true, false),
        Barang(Id.MOTOR_STARTER, Kategori.SUKU_CADANG, R.string.barang_motor_starter_nama, R.string.barang_motor_starter_desk, 310000, false, true, false),
        Barang(Id.KAPASITOR_STARTER, Kategori.SUKU_CADANG, R.string.barang_kapasitor_starter_nama, R.string.barang_kapasitor_starter_desk, 260000, false, true, false),
        Barang(Id.MOTOR_ALTERNATOR, Kategori.SUKU_CADANG, R.string.barang_motor_alternator_nama, R.string.barang_motor_alternator_desk, 310000, false, true, false),
        Barang(Id.KAPASITOR_ALTERNATOR, Kategori.SUKU_CADANG, R.string.barang_kapasitor_alternator_nama, R.string.barang_kapasitor_alternator_desk, 260000, false, true, false),
        Barang(Id.MODUL_CHARGER_AKI, Kategori.SUKU_CADANG, R.string.barang_modul_charger_aki_nama, R.string.barang_modul_charger_aki_desk, 310000, false, true, false),
        Barang(Id.KABEL_CHARGER_AKI, Kategori.SUKU_CADANG, R.string.barang_kabel_charger_aki_nama, R.string.barang_kabel_charger_aki_desk, 260000, false, true, false),
        Barang(Id.POMPA_BAN, Kategori.SUKU_CADANG, R.string.barang_pompa_ban_nama, R.string.barang_pompa_ban_desk, 320000, false, true, false),
        Barang(Id.SELANG_BAN, Kategori.SUKU_CADANG, R.string.barang_selang_ban_nama, R.string.barang_selang_ban_desk, 270000, false, true, false),
        Barang(Id.MOTOR_BALANCING, Kategori.SUKU_CADANG, R.string.barang_motor_balancing_nama, R.string.barang_motor_balancing_desk, 320000, false, true, false),
        Barang(Id.KAPASITOR_BALANCING, Kategori.SUKU_CADANG, R.string.barang_kapasitor_balancing_nama, R.string.barang_kapasitor_balancing_desk, 270000, false, true, false),
        Barang(Id.MODUL_SPOORING, Kategori.SUKU_CADANG, R.string.barang_modul_spooring_nama, R.string.barang_modul_spooring_desk, 320000, false, true, false),
        Barang(Id.SENSOR_SPOORING, Kategori.SUKU_CADANG, R.string.barang_sensor_spooring_nama, R.string.barang_sensor_spooring_desk, 270000, false, true, false),
        Barang(Id.MOTOR_GENSET, Kategori.SUKU_CADANG, R.string.barang_motor_genset_nama, R.string.barang_motor_genset_desk, 320000, false, true, false),
        Barang(Id.KAPASITOR_GENSET, Kategori.SUKU_CADANG, R.string.barang_kapasitor_genset_nama, R.string.barang_kapasitor_genset_desk, 270000, false, true, false),
        Barang(Id.POMPA_OLI, Kategori.SUKU_CADANG, R.string.barang_pompa_oli_nama, R.string.barang_pompa_oli_desk, 320000, false, true, false),
        Barang(Id.SELANG_OLI, Kategori.SUKU_CADANG, R.string.barang_selang_oli_nama, R.string.barang_selang_oli_desk, 270000, false, true, false),
        Barang(Id.MODUL_OBD, Kategori.SUKU_CADANG, R.string.barang_modul_obd_nama, R.string.barang_modul_obd_desk, 320000, false, true, false),
        Barang(Id.KABEL_OBD, Kategori.SUKU_CADANG, R.string.barang_kabel_obd_nama, R.string.barang_kabel_obd_desk, 270000, false, true, false),
        Barang(Id.BATERAI_RAMBUT, Kategori.SUKU_CADANG, R.string.barang_baterai_rambut_nama, R.string.barang_baterai_rambut_desk, 330000, false, true, false),
        Barang(Id.TOMBOL_RAMBUT, Kategori.SUKU_CADANG, R.string.barang_tombol_rambut_nama, R.string.barang_tombol_rambut_desk, 270000, false, true, false),
        Barang(Id.ELEMEN_KERITING, Kategori.SUKU_CADANG, R.string.barang_elemen_keriting_nama, R.string.barang_elemen_keriting_desk, 330000, false, true, false),
        Barang(Id.TERMOSTAT_KERITING, Kategori.SUKU_CADANG, R.string.barang_termostat_keriting_nama, R.string.barang_termostat_keriting_desk, 280000, false, true, false),
        Barang(Id.ELEMEN_PELURUS, Kategori.SUKU_CADANG, R.string.barang_elemen_pelurus_nama, R.string.barang_elemen_pelurus_desk, 330000, false, true, false),
        Barang(Id.TERMOSTAT_PELURUS, Kategori.SUKU_CADANG, R.string.barang_termostat_pelurus_nama, R.string.barang_termostat_pelurus_desk, 280000, false, true, false),
        Barang(Id.ELEMEN_KUKU, Kategori.SUKU_CADANG, R.string.barang_elemen_kuku_nama, R.string.barang_elemen_kuku_desk, 330000, false, true, false),
        Barang(Id.TERMOSTAT_KUKU, Kategori.SUKU_CADANG, R.string.barang_termostat_kuku_nama, R.string.barang_termostat_kuku_desk, 280000, false, true, false),
        Barang(Id.FILTER_FILTER, Kategori.SUKU_CADANG, R.string.barang_filter_filter_nama, R.string.barang_filter_filter_desk, 330000, false, true, false),
        Barang(Id.POMPA_FILTER, Kategori.SUKU_CADANG, R.string.barang_pompa_filter_nama, R.string.barang_pompa_filter_desk, 280000, false, true, false),
        Barang(Id.MOTOR_TREADMILL, Kategori.SUKU_CADANG, R.string.barang_motor_treadmill_nama, R.string.barang_motor_treadmill_desk, 330000, false, true, false),
        Barang(Id.KAPASITOR_TREADMILL, Kategori.SUKU_CADANG, R.string.barang_kapasitor_treadmill_nama, R.string.barang_kapasitor_treadmill_desk, 280000, false, true, false),
        Barang(Id.MOTOR_SEPEDA, Kategori.SUKU_CADANG, R.string.barang_motor_sepeda_nama, R.string.barang_motor_sepeda_desk, 340000, false, true, false),
        Barang(Id.KAPASITOR_SEPEDA, Kategori.SUKU_CADANG, R.string.barang_kapasitor_sepeda_nama, R.string.barang_kapasitor_sepeda_desk, 280000, false, true, false),
        Barang(Id.MOTOR_ELIPS, Kategori.SUKU_CADANG, R.string.barang_motor_elips_nama, R.string.barang_motor_elips_desk, 340000, false, true, false),
        Barang(Id.KAPASITOR_ELIPS, Kategori.SUKU_CADANG, R.string.barang_kapasitor_elips_nama, R.string.barang_kapasitor_elips_desk, 280000, false, true, false),
        Barang(Id.MOTOR_DAYUNG, Kategori.SUKU_CADANG, R.string.barang_motor_dayung_nama, R.string.barang_motor_dayung_desk, 340000, false, true, false),
        Barang(Id.KAPASITOR_DAYUNG, Kategori.SUKU_CADANG, R.string.barang_kapasitor_dayung_nama, R.string.barang_kapasitor_dayung_desk, 290000, false, true, false),
        Barang(Id.ELEMEN_SAUNA, Kategori.SUKU_CADANG, R.string.barang_elemen_sauna_nama, R.string.barang_elemen_sauna_desk, 340000, false, true, false),
        Barang(Id.TERMOSTAT_SAUNA, Kategori.SUKU_CADANG, R.string.barang_termostat_sauna_nama, R.string.barang_termostat_sauna_desk, 290000, false, true, false),
        Barang(Id.FILTER_OKSIGEN, Kategori.SUKU_CADANG, R.string.barang_filter_oksigen_nama, R.string.barang_filter_oksigen_desk, 340000, false, true, false),
        Barang(Id.POMPA_OKSIGEN, Kategori.SUKU_CADANG, R.string.barang_pompa_oksigen_nama, R.string.barang_pompa_oksigen_desk, 290000, false, true, false),
        Barang(Id.BATERAI_NEBULIZER, Kategori.SUKU_CADANG, R.string.barang_baterai_nebulizer_nama, R.string.barang_baterai_nebulizer_desk, 340000, false, true, false),
        Barang(Id.TOMBOL_NEBULIZER, Kategori.SUKU_CADANG, R.string.barang_tombol_nebulizer_nama, R.string.barang_tombol_nebulizer_desk, 290000, false, true, false),
        Barang(Id.BATERAI_TENSI, Kategori.SUKU_CADANG, R.string.barang_baterai_tensi_nama, R.string.barang_baterai_tensi_desk, 350000, false, true, false),
        Barang(Id.TOMBOL_TENSI, Kategori.SUKU_CADANG, R.string.barang_tombol_tensi_nama, R.string.barang_tombol_tensi_desk, 290000, false, true, false),
        Barang(Id.BATERAI_GULA, Kategori.SUKU_CADANG, R.string.barang_baterai_gula_nama, R.string.barang_baterai_gula_desk, 350000, false, true, false),
        Barang(Id.TOMBOL_GULA, Kategori.SUKU_CADANG, R.string.barang_tombol_gula_nama, R.string.barang_tombol_gula_desk, 290000, false, true, false),
        Barang(Id.BATERAI_TERMO, Kategori.SUKU_CADANG, R.string.barang_baterai_termo_nama, R.string.barang_baterai_termo_desk, 350000, false, true, false),
        Barang(Id.TOMBOL_TERMO, Kategori.SUKU_CADANG, R.string.barang_tombol_termo_nama, R.string.barang_tombol_termo_desk, 290000, false, true, false),
        Barang(Id.MOTOR_KURSI_RODA, Kategori.SUKU_CADANG, R.string.barang_motor_kursi_roda_nama, R.string.barang_motor_kursi_roda_desk, 350000, false, true, false),
        Barang(Id.KAPASITOR_KURSI_RODA, Kategori.SUKU_CADANG, R.string.barang_kapasitor_kursi_roda_nama, R.string.barang_kapasitor_kursi_roda_desk, 300000, false, true, false),
        Barang(Id.BATERAI_DENGAR, Kategori.SUKU_CADANG, R.string.barang_baterai_dengar_nama, R.string.barang_baterai_dengar_desk, 350000, false, true, false),
        Barang(Id.TOMBOL_DENGAR, Kategori.SUKU_CADANG, R.string.barang_tombol_dengar_nama, R.string.barang_tombol_dengar_desk, 300000, false, true, false),
        Barang(Id.ELEMEN_SUSU, Kategori.SUKU_CADANG, R.string.barang_elemen_susu_nama, R.string.barang_elemen_susu_desk, 350000, false, true, false),
        Barang(Id.TERMOSTAT_SUSU, Kategori.SUKU_CADANG, R.string.barang_termostat_susu_nama, R.string.barang_termostat_susu_desk, 300000, false, true, false),
        Barang(Id.MOTOR_AYUN, Kategori.SUKU_CADANG, R.string.barang_motor_ayun_nama, R.string.barang_motor_ayun_desk, 350000, false, true, false),
        Barang(Id.KAPASITOR_AYUN, Kategori.SUKU_CADANG, R.string.barang_kapasitor_ayun_nama, R.string.barang_kapasitor_ayun_desk, 300000, false, true, false),
        Barang(Id.MODUL_BAYI, Kategori.SUKU_CADANG, R.string.barang_modul_bayi_nama, R.string.barang_modul_bayi_desk, 360000, false, true, false),
        Barang(Id.BATERAI_BAYI, Kategori.SUKU_CADANG, R.string.barang_baterai_bayi_nama, R.string.barang_baterai_bayi_desk, 300000, false, true, false),
        Barang(Id.BATERAI_ASI, Kategori.SUKU_CADANG, R.string.barang_baterai_asi_nama, R.string.barang_baterai_asi_desk, 360000, false, true, false),
        Barang(Id.TOMBOL_ASI, Kategori.SUKU_CADANG, R.string.barang_tombol_asi_nama, R.string.barang_tombol_asi_desk, 300000, false, true, false),
        Barang(Id.MOTOR_HEWAN, Kategori.SUKU_CADANG, R.string.barang_motor_hewan_nama, R.string.barang_motor_hewan_desk, 360000, false, true, false),
        Barang(Id.KAPASITOR_HEWAN, Kategori.SUKU_CADANG, R.string.barang_kapasitor_hewan_nama, R.string.barang_kapasitor_hewan_desk, 300000, false, true, false),
        Barang(Id.MOTOR_PAKAN, Kategori.SUKU_CADANG, R.string.barang_motor_pakan_nama, R.string.barang_motor_pakan_desk, 360000, false, true, false),
        Barang(Id.KAPASITOR_PAKAN, Kategori.SUKU_CADANG, R.string.barang_kapasitor_pakan_nama, R.string.barang_kapasitor_pakan_desk, 300000, false, true, false),
        Barang(Id.POMPA_AKUARIUM, Kategori.SUKU_CADANG, R.string.barang_pompa_akuarium_nama, R.string.barang_pompa_akuarium_desk, 360000, false, true, false),
        Barang(Id.SELANG_AKUARIUM, Kategori.SUKU_CADANG, R.string.barang_selang_akuarium_nama, R.string.barang_selang_akuarium_desk, 310000, false, true, false),
        Barang(Id.MODUL_GITAR, Kategori.SUKU_CADANG, R.string.barang_modul_gitar_nama, R.string.barang_modul_gitar_desk, 360000, false, true, false),
        Barang(Id.SENAR_GITAR, Kategori.SUKU_CADANG, R.string.barang_senar_gitar_nama, R.string.barang_senar_gitar_desk, 310000, false, true, false),
        Barang(Id.MODUL_PIANO, Kategori.SUKU_CADANG, R.string.barang_modul_piano_nama, R.string.barang_modul_piano_desk, 370000, false, true, false),
        Barang(Id.TOMBOL_PIANO, Kategori.SUKU_CADANG, R.string.barang_tombol_piano_nama, R.string.barang_tombol_piano_desk, 310000, false, true, false),
        Barang(Id.MODUL_DRUM, Kategori.SUKU_CADANG, R.string.barang_modul_drum_nama, R.string.barang_modul_drum_desk, 370000, false, true, false),
        Barang(Id.PAD_DRUM, Kategori.SUKU_CADANG, R.string.barang_pad_drum_nama, R.string.barang_pad_drum_desk, 310000, false, true, false),
        Barang(Id.ELEMEN_KAOS, Kategori.SUKU_CADANG, R.string.barang_elemen_kaos_nama, R.string.barang_elemen_kaos_desk, 370000, false, true, false),
        Barang(Id.TERMOSTAT_KAOS, Kategori.SUKU_CADANG, R.string.barang_termostat_kaos_nama, R.string.barang_termostat_kaos_desk, 310000, false, true, false),
        Barang(Id.MOTOR_SABLON, Kategori.SUKU_CADANG, R.string.barang_motor_sablon_nama, R.string.barang_motor_sablon_desk, 370000, false, true, false),
        Barang(Id.KAPASITOR_SABLON, Kategori.SUKU_CADANG, R.string.barang_kapasitor_sablon_nama, R.string.barang_kapasitor_sablon_desk, 310000, false, true, false),
        Barang(Id.MOTOR_BORDIR, Kategori.SUKU_CADANG, R.string.barang_motor_bordir_nama, R.string.barang_motor_bordir_desk, 370000, false, true, false),
        Barang(Id.KAPASITOR_BORDIR, Kategori.SUKU_CADANG, R.string.barang_kapasitor_bordir_nama, R.string.barang_kapasitor_bordir_desk, 310000, false, true, false),
        Barang(Id.MOTOR_OBRAS, Kategori.SUKU_CADANG, R.string.barang_motor_obras_nama, R.string.barang_motor_obras_desk, 370000, false, true, false),
        Barang(Id.KAPASITOR_OBRAS, Kategori.SUKU_CADANG, R.string.barang_kapasitor_obras_nama, R.string.barang_kapasitor_obras_desk, 320000, false, true, false),
        Barang(Id.MATA_KAIN, Kategori.SUKU_CADANG, R.string.barang_mata_kain_nama, R.string.barang_mata_kain_desk, 380000, false, true, false),
        Barang(Id.MOTOR_KAIN, Kategori.SUKU_CADANG, R.string.barang_motor_kain_nama, R.string.barang_motor_kain_desk, 320000, false, true, false),
        Barang(Id.MOTOR_SEALER, Kategori.SUKU_CADANG, R.string.barang_motor_sealer_nama, R.string.barang_motor_sealer_desk, 380000, false, true, false),
        Barang(Id.KAPASITOR_SEALER, Kategori.SUKU_CADANG, R.string.barang_kapasitor_sealer_nama, R.string.barang_kapasitor_sealer_desk, 320000, false, true, false),
        Barang(Id.ELEMEN_SOUSVIDE, Kategori.SUKU_CADANG, R.string.barang_elemen_sousvide_nama, R.string.barang_elemen_sousvide_desk, 380000, false, true, false),
        Barang(Id.TERMOSTAT_SOUSVIDE, Kategori.SUKU_CADANG, R.string.barang_termostat_sousvide_nama, R.string.barang_termostat_sousvide_desk, 320000, false, true, false),
        Barang(Id.MATA_SLICER, Kategori.SUKU_CADANG, R.string.barang_mata_slicer_nama, R.string.barang_mata_slicer_desk, 380000, false, true, false),
        Barang(Id.MOTOR_SLICER, Kategori.SUKU_CADANG, R.string.barang_motor_slicer_nama, R.string.barang_motor_slicer_desk, 320000, false, true, false),
        Barang(Id.MOTOR_BUMBU, Kategori.SUKU_CADANG, R.string.barang_motor_bumbu_nama, R.string.barang_motor_bumbu_desk, 380000, false, true, false),
        Barang(Id.KAPASITOR_BUMBU, Kategori.SUKU_CADANG, R.string.barang_kapasitor_bumbu_nama, R.string.barang_kapasitor_bumbu_desk, 320000, false, true, false),
        Barang(Id.ELEMEN_DEHIDRATOR, Kategori.SUKU_CADANG, R.string.barang_elemen_dehidrator_nama, R.string.barang_elemen_dehidrator_desk, 380000, false, true, false),
        Barang(Id.TERMOSTAT_DEHIDRATOR, Kategori.SUKU_CADANG, R.string.barang_termostat_dehidrator_nama, R.string.barang_termostat_dehidrator_desk, 320000, false, true, false),
        Barang(Id.MOTOR_SOSIS, Kategori.SUKU_CADANG, R.string.barang_motor_sosis_nama, R.string.barang_motor_sosis_desk, 390000, false, true, false),
        Barang(Id.KAPASITOR_SOSIS, Kategori.SUKU_CADANG, R.string.barang_kapasitor_sosis_nama, R.string.barang_kapasitor_sosis_desk, 330000, false, true, false),
        Barang(Id.MOTOR_TAHU, Kategori.SUKU_CADANG, R.string.barang_motor_tahu_nama, R.string.barang_motor_tahu_desk, 390000, false, true, false),
        Barang(Id.KAPASITOR_TAHU, Kategori.SUKU_CADANG, R.string.barang_kapasitor_tahu_nama, R.string.barang_kapasitor_tahu_desk, 330000, false, true, false),
        Barang(Id.MATA_KERTAS, Kategori.SUKU_CADANG, R.string.barang_mata_kertas_nama, R.string.barang_mata_kertas_desk, 390000, false, true, false),
        Barang(Id.MOTOR_KERTAS, Kategori.SUKU_CADANG, R.string.barang_motor_kertas_nama, R.string.barang_motor_kertas_desk, 330000, false, true, false),
        Barang(Id.KOMPRESOR_COOLER, Kategori.SUKU_CADANG, R.string.barang_kompresor_cooler_nama, R.string.barang_kompresor_cooler_desk, 390000, false, true, false),
        Barang(Id.KIPAS_COOLER, Kategori.SUKU_CADANG, R.string.barang_kipas_cooler_nama, R.string.barang_kipas_cooler_desk, 330000, false, true, false)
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
    const val ELEMEN_SETRIKA = "elemen_setrika"
    const val THERMOSTAT_SETRIKA = "thermostat_setrika"
    const val DINAMO_BLENDER = "dinamo_blender"
    const val PISAU_BLENDER = "pisau_blender"
    const val ELEMEN_DISPENSER = "elemen_dispenser"
    const val KERAN_DISPENSER = "keran_dispenser"
    const val MAGNETRON = "magnetron"
    const val SAKLAR_PINTU_MW = "saklar_pintu_mw"
    const val DINAMO_POMPA = "dinamo_pompa"
    const val KAPASITOR_POMPA = "kapasitor_pompa"
    const val MODUL_POWER_SPEAKER = "modul_power_speaker"
    const val DRIVER_SPEAKER = "driver_speaker"
    const val BATERAI_LAPTOP = "baterai_laptop"
    const val KIPAS_LAPTOP = "kipas_laptop"
    const val LAYAR_LAPTOP = "layar_laptop"
    const val ROL_PRINTER = "rol_printer"
    const val HEAD_PRINTER = "head_printer"
    const val ELEMEN_OVEN = "elemen_oven"
    const val THERMOSTAT_OVEN = "thermostat_oven"
    const val DINAMO_MIXER = "dinamo_mixer"
    const val GIGI_MIXER = "gigi_mixer"
    const val ELEMEN_HAIRDRYER = "elemen_hairdryer"
    const val MOTOR_HAIRDRYER = "motor_hairdryer"
    const val MOTOR_VACUUM = "motor_vacuum"
    const val FILTER_VACUUM = "filter_vacuum"
    const val ELEMEN_TOASTER = "elemen_toaster"
    const val THERMOSTAT_TOASTER = "thermostat_toaster"
    const val POMPA_KOPI = "pompa_kopi"
    const val ELEMEN_KOPI = "elemen_kopi"
    const val ELEMEN_KETEL = "elemen_ketel"
    const val THERMOSTAT_KETEL = "thermostat_ketel"
    const val ELEMEN_AIRFRYER = "elemen_airfryer"
    const val KIPAS_AIRFRYER = "kipas_airfryer"
    const val DINAMO_JUICER = "dinamo_juicer"
    const val PISAU_JUICER = "pisau_juicer"
    const val ELEMEN_WATERHEATER = "elemen_waterheater"
    const val THERMOSTAT_WATERHEATER = "thermostat_waterheater"
    const val MOTOR_EXHAUST = "motor_exhaust"
    const val BALING_EXHAUST = "baling_exhaust"
    const val POMPA_DISHWASHER = "pompa_dishwasher"
    const val ELEMEN_DISHWASHER = "elemen_dishwasher"
    const val SELANG_KOMPOR = "selang_kompor"
    const val PEMANTIK_KOMPOR = "pemantik_kompor"
    const val BURNER_KOMPOR = "burner_kompor"
    const val FILTER_PURIFIER = "filter_purifier"
    const val KIPAS_PURIFIER = "kipas_purifier"
    const val KOMPRESOR_FREEZER = "kompresor_freezer"
    const val THERMOSTAT_FREEZER = "thermostat_freezer"
    const val DINAMO_JAHIT = "dinamo_jahit"
    const val JARUM_JAHIT = "jarum_jahit"
    const val BATERAI_CUKUR = "baterai_cukur"
    const val PISAU_CUKUR = "pisau_cukur"
    const val DINAMO_PLAFON = "dinamo_plafon"
    const val KAPASITOR_PLAFON = "kapasitor_plafon"
    const val ELEMEN_HEATER = "elemen_heater"
    const val THERMOSTAT_HEATER = "thermostat_heater"
    const val SPEAKER_RADIO = "speaker_radio"
    const val TUNER_RADIO = "tuner_radio"
    const val MOTOR_PIJAT = "motor_pijat"
    const val BATERAI_PIJAT = "baterai_pijat"
    const val ULTRASONIK_HUMIDIFIER = "ultrasonik_humidifier"
    const val KIPAS_HUMIDIFIER = "kipas_humidifier"
    const val KOMPRESOR_DEHUMIDIFIER = "kompresor_dehumidifier"
    const val KIPAS_DEHUMIDIFIER = "kipas_dehumidifier"
    const val ELEMEN_KOMPOR_LISTRIK = "elemen_kompor_listrik"
    const val THERMOSTAT_KOMPOR_LISTRIK = "thermostat_kompor_listrik"
    const val KOMPRESOR_ES = "kompresor_es"
    const val POMPA_ES = "pompa_es"
    const val ELEMEN_DRYER = "elemen_dryer"
    const val DINAMO_DRYER = "dinamo_dryer"
    const val BOHLAM_LAMPU = "bohlam_lampu"
    const val SAKLAR_LAMPU = "saklar_lampu"
    const val MESIN_JAM = "mesin_jam"
    const val BATERAI_JAM = "baterai_jam"
    const val JARUM_JAM = "jarum_jam"
    const val LAMPU_PROYEKTOR = "lampu_proyektor"
    const val KIPAS_PROYEKTOR = "kipas_proyektor"
    const val BEL_TELEPON = "bel_telepon"
    const val TOMBOL_TELEPON = "tombol_telepon"
    const val BATERAI_KAMERA = "baterai_kamera"
    const val LENSA_KAMERA = "lensa_kamera"
    const val SENSOR_KAMERA = "sensor_kamera"
    const val ROL_FOTOCOPY = "rol_fotocopy"
    const val DRUM_FOTOCOPY = "drum_fotocopy"
    const val LAMPU_SCANNER = "lampu_scanner"
    const val ROL_SCANNER = "rol_scanner"
    const val DINAMO_BOR = "dinamo_bor"
    const val MATA_BOR = "mata_bor"
    const val DINAMO_GERINDA = "dinamo_gerinda"
    const val MATA_GERINDA = "mata_gerinda"
    const val TRAFO_LAS = "trafo_las"
    const val STANG_LAS = "stang_las"
    const val MOTOR_KOMPRESOR = "motor_kompresor"
    const val KATUP_KOMPRESOR = "katup_kompresor"
    const val MESIN_RUMPUT = "mesin_rumput"
    const val PISAU_RUMPUT = "pisau_rumput"
    const val ELEMEN_SLOWCOOKER = "elemen_slowcooker"
    const val TERMOSTAT_SLOWCOOKER = "termostat_slowcooker"
    const val MOTOR_PROCESSOR = "motor_processor"
    const val PISAU_PROCESSOR = "pisau_processor"
    const val ELEMEN_GRILL = "elemen_grill"
    const val TERMOSTAT_GRILL = "termostat_grill"
    const val KATUP_PRESTO = "katup_presto"
    const val KARET_PRESTO = "karet_presto"
    const val MOTOR_ROTI = "motor_roti"
    const val LOYANG_ROTI = "loyang_roti"
    const val MOTOR_ESKRIM = "motor_eskrim"
    const val MANGKUK_ESKRIM = "mangkuk_eskrim"
    const val MOTOR_SIKAT = "motor_sikat"
    const val BATERAI_SIKAT = "baterai_sikat"
    const val KEPALA_SIKAT = "kepala_sikat"
    const val ROL_FAX = "rol_fax"
    const val MODEM_FAX = "modem_fax"
    const val DINAMO_GERGAJI = "dinamo_gergaji"
    const val MATA_GERGAJI = "mata_gergaji"
    const val ELEMEN_POPCORN = "elemen_popcorn"
    const val MOTOR_POPCORN = "motor_popcorn"
    const val ELEMEN_WAFFLE = "elemen_waffle"
    const val TERMOSTAT_WAFFLE = "termostat_waffle"
    const val ELEMEN_DONAT = "elemen_donat"
    const val TERMOSTAT_DONAT = "termostat_donat"
    const val ELEMEN_SANDWICH = "elemen_sandwich"
    const val TERMOSTAT_SANDWICH = "termostat_sandwich"
    const val MOTOR_KEDELAI = "motor_kedelai"
    const val ELEMEN_KEDELAI = "elemen_kedelai"
    const val ELEMEN_YOGURT = "elemen_yogurt"
    const val TERMOSTAT_YOGURT = "termostat_yogurt"
    const val PISAU_SERUT = "pisau_serut"
    const val MOTOR_SERUT = "motor_serut"
    const val ELEMEN_TEH = "elemen_teh"
    const val TERMOSTAT_TEH = "termostat_teh"
    const val ELEMEN_COKELAT = "elemen_cokelat"
    const val MOTOR_COKELAT = "motor_cokelat"
    const val KOMPRESOR_ESBATU = "kompresor_esbatu"
    const val KIPAS_ESBATU = "kipas_esbatu"
    const val MOTOR_SMOOTHIE = "motor_smoothie"
    const val KAPASITOR_SMOOTHIE = "kapasitor_smoothie"
    const val MOTOR_MILKSHAKE = "motor_milkshake"
    const val KAPASITOR_MILKSHAKE = "kapasitor_milkshake"
    const val MATA_PAGAR = "mata_pagar"
    const val MOTOR_PAGAR = "motor_pagar"
    const val POMPA_SEMPROT = "pompa_semprot"
    const val SELANG_SEMPROT = "selang_semprot"
    const val MOTOR_DAUN = "motor_daun"
    const val BALING_DAUN = "baling_daun"
    const val MATA_KAYU = "mata_kayu"
    const val MOTOR_KAYU = "motor_kayu"
    const val MOTOR_AMPLAS = "motor_amplas"
    const val KAPASITOR_AMPLAS = "kapasitor_amplas"
    const val MATA_KERAMIK = "mata_keramik"
    const val MOTOR_KERAMIK = "motor_keramik"
    const val MATA_BESI = "mata_besi"
    const val MOTOR_BESI = "motor_besi"
    const val MATA_KACA = "mata_kaca"
    const val MOTOR_KACA = "motor_kaca"
    const val MATA_PIPA = "mata_pipa"
    const val MOTOR_PIPA = "motor_pipa"
    const val MOTOR_PEL = "motor_pel"
    const val KAPASITOR_PEL = "kapasitor_pel"
    const val POMPA_KARPET = "pompa_karpet"
    const val SELANG_KARPET = "selang_karpet"
    const val ELEMEN_UAP = "elemen_uap"
    const val TERMOSTAT_UAP = "termostat_uap"
    const val BATERAI_TIMBANGAN = "baterai_timbangan"
    const val TOMBOL_TIMBANGAN = "tombol_timbangan"
    const val BATERAI_SENTER = "baterai_senter"
    const val TOMBOL_SENTER = "tombol_senter"
    const val BATERAI_WEKER = "baterai_weker"
    const val TOMBOL_WEKER = "tombol_weker"
    const val BATERAI_KIPAS_MINI = "baterai_kipas_mini"
    const val TOMBOL_KIPAS_MINI = "tombol_kipas_mini"
    const val BATERAI_RADIO_SAKU = "baterai_radio_saku"
    const val TOMBOL_RADIO_SAKU = "tombol_radio_saku"
    const val MOTOR_DAGING = "motor_daging"
    const val KAPASITOR_DAGING = "kapasitor_daging"
    const val MOTOR_GILING_KOPI = "motor_giling_kopi"
    const val KAPASITOR_GILING_KOPI = "kapasitor_giling_kopi"
    const val MOTOR_PASTA = "motor_pasta"
    const val KAPASITOR_PASTA = "kapasitor_pasta"
    const val ELEMEN_INDUKSI = "elemen_induksi"
    const val TERMOSTAT_INDUKSI = "termostat_induksi"
    const val MATA_SAYUR = "mata_sayur"
    const val MOTOR_SAYUR = "motor_sayur"
    const val MOTOR_KENTANG = "motor_kentang"
    const val KAPASITOR_KENTANG = "kapasitor_kentang"
    const val ELEMEN_SATE = "elemen_sate"
    const val TERMOSTAT_SATE = "termostat_sate"
    const val ELEMEN_PIRING = "elemen_piring"
    const val TERMOSTAT_PIRING = "termostat_piring"
    const val ELEMEN_STERIL = "elemen_steril"
    const val TERMOSTAT_STERIL = "termostat_steril"
    const val ELEMEN_GORENG = "elemen_goreng"
    const val TERMOSTAT_GORENG = "termostat_goreng"
    const val ELEMEN_KUE = "elemen_kue"
    const val TERMOSTAT_KUE = "termostat_kue"
    const val MATA_BUBUT = "mata_bubut"
    const val MOTOR_BUBUT = "motor_bubut"
    const val MATA_FRAIS = "mata_frais"
    const val MOTOR_FRAIS = "motor_frais"
    const val MATA_PLASMA = "mata_plasma"
    const val MOTOR_PLASMA = "motor_plasma"
    const val MOTOR_POLES = "motor_poles"
    const val KAPASITOR_POLES = "kapasitor_poles"
    const val MATA_PITA = "mata_pita"
    const val MOTOR_PITA = "motor_pita"
    const val MATA_PLANER = "mata_planer"
    const val MOTOR_PLANER = "motor_planer"
    const val MATA_ROUTER = "mata_router"
    const val MOTOR_ROUTER = "motor_router"
    const val POMPA_CAT = "pompa_cat"
    const val SELANG_CAT = "selang_cat"
    const val POMPA_DONGKRAK = "pompa_dongkrak"
    const val SELANG_DONGKRAK = "selang_dongkrak"
    const val POMPA_PRESS = "pompa_press"
    const val SELANG_PRESS = "selang_press"
    const val MOTOR_AUGER = "motor_auger"
    const val KAPASITOR_AUGER = "kapasitor_auger"
    const val MATA_RANTAI = "mata_rantai"
    const val MOTOR_RANTAI = "motor_rantai"
    const val MATA_BETON = "mata_beton"
    const val MOTOR_BETON = "motor_beton"
    const val MODUL_LASER = "modul_laser"
    const val BATERAI_LASER = "baterai_laser"
    const val POMPA_BENGKOK = "pompa_bengkok"
    const val SELANG_BENGKOK = "selang_bengkok"
    const val MOTOR_MAGNET = "motor_magnet"
    const val KAPASITOR_MAGNET = "kapasitor_magnet"
    const val POMPA_SIRAM = "pompa_siram"
    const val SELANG_SIRAM = "selang_siram"
    const val MATA_RANTING = "mata_ranting"
    const val MOTOR_RANTING = "motor_ranting"
    const val MATA_CACAH = "mata_cacah"
    const val MOTOR_CACAH = "motor_cacah"
    const val MOTOR_TRAKTOR = "motor_traktor"
    const val KAPASITOR_TRAKTOR = "kapasitor_traktor"
    const val POMPA_SOFA = "pompa_sofa"
    const val SELANG_SOFA = "selang_sofa"
    const val MODUL_JENDELA = "modul_jendela"
    const val BATERAI_JENDELA = "baterai_jendela"
    const val MODUL_ROBOT = "modul_robot"
    const val BATERAI_ROBOT = "baterai_robot"
    const val ELEMEN_TANGAN = "elemen_tangan"
    const val TERMOSTAT_TANGAN = "termostat_tangan"
    const val MOTOR_SEPATU = "motor_sepatu"
    const val KAPASITOR_SEPATU = "kapasitor_sepatu"
    const val MODUL_KONSOL = "modul_konsol"
    const val TOMBOL_KONSOL = "tombol_konsol"
    const val MODUL_TABLET = "modul_tablet"
    const val BATERAI_TABLET = "baterai_tablet"
    const val MODUL_JAM_TANGAN = "modul_jam_tangan"
    const val BATERAI_JAM_TANGAN = "baterai_jam_tangan"
    const val MODUL_DRONE = "modul_drone"
    const val BATERAI_DRONE = "baterai_drone"
    const val MODUL_CCTV = "modul_cctv"
    const val LENSA_CCTV = "lensa_cctv"
    const val MODUL_MONITOR = "modul_monitor"
    const val LAYAR_MONITOR = "layar_monitor"
    const val MODUL_KEYBOARD = "modul_keyboard"
    const val TOMBOL_KEYBOARD = "tombol_keyboard"
    const val MODUL_HEADPHONE = "modul_headphone"
    const val BATERAI_HEADPHONE = "baterai_headphone"
    const val MODUL_POWERBANK = "modul_powerbank"
    const val BATERAI_POWERBANK = "baterai_powerbank"
    const val MODUL_CHARGER = "modul_charger"
    const val PORT_CHARGER = "port_charger"
    const val MODUL_KASIR = "modul_kasir"
    const val LACI_KASIR = "laci_kasir"
    const val MODUL_UANG = "modul_uang"
    const val ROL_UANG = "rol_uang"
    const val MODUL_ABSENSI = "modul_absensi"
    const val SENSOR_ABSENSI = "sensor_absensi"
    const val ELEMEN_LAMINASI = "elemen_laminasi"
    const val TERMOSTAT_LAMINASI = "termostat_laminasi"
    const val MOTOR_JILID = "motor_jilid"
    const val KAPASITOR_JILID = "kapasitor_jilid"
    const val MATA_SHREDDER = "mata_shredder"
    const val MOTOR_SHREDDER = "motor_shredder"
    const val MODUL_DVD = "modul_dvd"
    const val LENSA_DVD = "lensa_dvd"
    const val MODUL_DECODER = "modul_decoder"
    const val PORT_DECODER = "port_decoder"
    const val MODUL_ANTENA = "modul_antena"
    const val KABEL_ANTENA = "kabel_antena"
    const val MODUL_MIKROFON = "modul_mikrofon"
    const val TOMBOL_MIKROFON = "tombol_mikrofon"
    const val MODUL_MIXER_AUDIO = "modul_mixer_audio"
    const val TOMBOL_MIXER_AUDIO = "tombol_mixer_audio"
    const val MODUL_AMPLI = "modul_ampli"
    const val TOMBOL_AMPLI = "tombol_ampli"
    const val MODUL_KARAOKE = "modul_karaoke"
    const val LAYAR_KARAOKE = "layar_karaoke"
    const val MOTOR_STARTER = "motor_starter"
    const val KAPASITOR_STARTER = "kapasitor_starter"
    const val MOTOR_ALTERNATOR = "motor_alternator"
    const val KAPASITOR_ALTERNATOR = "kapasitor_alternator"
    const val MODUL_CHARGER_AKI = "modul_charger_aki"
    const val KABEL_CHARGER_AKI = "kabel_charger_aki"
    const val POMPA_BAN = "pompa_ban"
    const val SELANG_BAN = "selang_ban"
    const val MOTOR_BALANCING = "motor_balancing"
    const val KAPASITOR_BALANCING = "kapasitor_balancing"
    const val MODUL_SPOORING = "modul_spooring"
    const val SENSOR_SPOORING = "sensor_spooring"
    const val MOTOR_GENSET = "motor_genset"
    const val KAPASITOR_GENSET = "kapasitor_genset"
    const val POMPA_OLI = "pompa_oli"
    const val SELANG_OLI = "selang_oli"
    const val MODUL_OBD = "modul_obd"
    const val KABEL_OBD = "kabel_obd"
    const val BATERAI_RAMBUT = "baterai_rambut"
    const val TOMBOL_RAMBUT = "tombol_rambut"
    const val ELEMEN_KERITING = "elemen_keriting"
    const val TERMOSTAT_KERITING = "termostat_keriting"
    const val ELEMEN_PELURUS = "elemen_pelurus"
    const val TERMOSTAT_PELURUS = "termostat_pelurus"
    const val ELEMEN_KUKU = "elemen_kuku"
    const val TERMOSTAT_KUKU = "termostat_kuku"
    const val FILTER_FILTER = "filter_filter"
    const val POMPA_FILTER = "pompa_filter"
    const val MOTOR_TREADMILL = "motor_treadmill"
    const val KAPASITOR_TREADMILL = "kapasitor_treadmill"
    const val MOTOR_SEPEDA = "motor_sepeda"
    const val KAPASITOR_SEPEDA = "kapasitor_sepeda"
    const val MOTOR_ELIPS = "motor_elips"
    const val KAPASITOR_ELIPS = "kapasitor_elips"
    const val MOTOR_DAYUNG = "motor_dayung"
    const val KAPASITOR_DAYUNG = "kapasitor_dayung"
    const val ELEMEN_SAUNA = "elemen_sauna"
    const val TERMOSTAT_SAUNA = "termostat_sauna"
    const val FILTER_OKSIGEN = "filter_oksigen"
    const val POMPA_OKSIGEN = "pompa_oksigen"
    const val BATERAI_NEBULIZER = "baterai_nebulizer"
    const val TOMBOL_NEBULIZER = "tombol_nebulizer"
    const val BATERAI_TENSI = "baterai_tensi"
    const val TOMBOL_TENSI = "tombol_tensi"
    const val BATERAI_GULA = "baterai_gula"
    const val TOMBOL_GULA = "tombol_gula"
    const val BATERAI_TERMO = "baterai_termo"
    const val TOMBOL_TERMO = "tombol_termo"
    const val MOTOR_KURSI_RODA = "motor_kursi_roda"
    const val KAPASITOR_KURSI_RODA = "kapasitor_kursi_roda"
    const val BATERAI_DENGAR = "baterai_dengar"
    const val TOMBOL_DENGAR = "tombol_dengar"
    const val ELEMEN_SUSU = "elemen_susu"
    const val TERMOSTAT_SUSU = "termostat_susu"
    const val MOTOR_AYUN = "motor_ayun"
    const val KAPASITOR_AYUN = "kapasitor_ayun"
    const val MODUL_BAYI = "modul_bayi"
    const val BATERAI_BAYI = "baterai_bayi"
    const val BATERAI_ASI = "baterai_asi"
    const val TOMBOL_ASI = "tombol_asi"
    const val MOTOR_HEWAN = "motor_hewan"
    const val KAPASITOR_HEWAN = "kapasitor_hewan"
    const val MOTOR_PAKAN = "motor_pakan"
    const val KAPASITOR_PAKAN = "kapasitor_pakan"
    const val POMPA_AKUARIUM = "pompa_akuarium"
    const val SELANG_AKUARIUM = "selang_akuarium"
    const val MODUL_GITAR = "modul_gitar"
    const val SENAR_GITAR = "senar_gitar"
    const val MODUL_PIANO = "modul_piano"
    const val TOMBOL_PIANO = "tombol_piano"
    const val MODUL_DRUM = "modul_drum"
    const val PAD_DRUM = "pad_drum"
    const val ELEMEN_KAOS = "elemen_kaos"
    const val TERMOSTAT_KAOS = "termostat_kaos"
    const val MOTOR_SABLON = "motor_sablon"
    const val KAPASITOR_SABLON = "kapasitor_sablon"
    const val MOTOR_BORDIR = "motor_bordir"
    const val KAPASITOR_BORDIR = "kapasitor_bordir"
    const val MOTOR_OBRAS = "motor_obras"
    const val KAPASITOR_OBRAS = "kapasitor_obras"
    const val MATA_KAIN = "mata_kain"
    const val MOTOR_KAIN = "motor_kain"
    const val MOTOR_SEALER = "motor_sealer"
    const val KAPASITOR_SEALER = "kapasitor_sealer"
    const val ELEMEN_SOUSVIDE = "elemen_sousvide"
    const val TERMOSTAT_SOUSVIDE = "termostat_sousvide"
    const val MATA_SLICER = "mata_slicer"
    const val MOTOR_SLICER = "motor_slicer"
    const val MOTOR_BUMBU = "motor_bumbu"
    const val KAPASITOR_BUMBU = "kapasitor_bumbu"
    const val ELEMEN_DEHIDRATOR = "elemen_dehidrator"
    const val TERMOSTAT_DEHIDRATOR = "termostat_dehidrator"
    const val MOTOR_SOSIS = "motor_sosis"
    const val KAPASITOR_SOSIS = "kapasitor_sosis"
    const val MOTOR_TAHU = "motor_tahu"
    const val KAPASITOR_TAHU = "kapasitor_tahu"
    const val MATA_KERTAS = "mata_kertas"
    const val MOTOR_KERTAS = "motor_kertas"
    const val KOMPRESOR_COOLER = "kompresor_cooler"
    const val KIPAS_COOLER = "kipas_cooler"
}

