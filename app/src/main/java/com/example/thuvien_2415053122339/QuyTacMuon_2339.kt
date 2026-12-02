package com.example.thuvien_2415053122339
object QuyTacMuon_2339 {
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
}