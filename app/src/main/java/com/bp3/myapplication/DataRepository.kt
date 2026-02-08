package com.bp3.myapplication

object DataRepository {
    val listAnak = mutableListOf<Anak>()

    init {
        // Data dummy awal
        listAnak.add(
            Anak(
                "Aisyah Putri", "Ibu Siti", "normal", "24 bulan",
                "Perempuan", "85 cm", "11.5 kg",
                mutableListOf(
                    Pengukuran("15 Des 2025", "85 cm", "11.5 kg", "normal"),
                    Pengukuran("15 Nov 2025", "83 cm", "11.2 cm", "normal")
                )
            )
        )
        listAnak.add(
            Anak(
                "Raffa Ahmad", "Ibu Aminah", "gejala", "18 bulan",
                "Laki - laki", "78 cm", "9.2 kg",
                mutableListOf(
                    Pengukuran("15 Des 2025", "78 cm", "9.2 kg", "gejala"),
                    Pengukuran("15 Nov 2025", "76 cm", "8.8999999999 kg", "normal")
                )
            )
        )
        listAnak.add(
            Anak(
                "Farhan Maulana", "Ibu Rina", "stunting", "12 bulan",
                "Laki - laki", "70 cm", "7.8 kg",
                mutableListOf(
                    Pengukuran("15 Des 2025", "70 cm", "7.8 kg", "stunting"),
                    Pengukuran("15 Nov 2025", "68 cm", "7.5 kg", "normal")
                )
            )
        )
    }

    fun addAnak(anak: Anak) {
        listAnak.add(0, anak)
    }

    fun findAnak(nama: String): Anak? {
        return listAnak.find { it.nama == nama }
    }

    fun addPengukuranToAnak(namaAnak: String, pengukuran: Pengukuran) {
        findAnak(namaAnak)?.riwayatPengukuran?.add(0, pengukuran)
    }
}
