package com.example.thuvien_2415053122339 // Giữ đúng package mặc định của project bạn

data class PhieuMuon(
    val maPhieu_2339: String,
    val tenSach_2339: String,
    val soNgay_2339: Int,
    val phi_2339: Int
)
fun String.chuanHoaTen_2339(): String {
    return this.trim().replace("\\s+".toRegex(), " ")
}