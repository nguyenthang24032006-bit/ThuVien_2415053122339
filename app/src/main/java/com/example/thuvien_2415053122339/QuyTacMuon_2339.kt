package com.example.thuvien_2415053122339
object QuyTacMuon_2339 {
    const val TOI_DA_PHIEU_2339 = 5

    fun taoMaPhieu_2339(thuTu: Int): String {
        val soFormat = thuTu.toString().padStart(2, '0')
        return "PM$soFormat-2339"
    }

    fun tinhPhi_2339(soNgay: Int): Int {
        return if (soNgay <= 7) {
            soNgay * 2000
        } else {
            7 * 2000 + (soNgay - 7) * 3000
        }
    }

    fun choPhepMuon_2339(soDangMuon: Int): Boolean {
        return soDangMuon < TOI_DA_PHIEU_2339
    }

    fun giaHan_2339(soNgay: Int): Int? {
        val ngayMoi = soNgay + 3
        return if (ngayMoi > 30) null else ngayMoi
    }
}