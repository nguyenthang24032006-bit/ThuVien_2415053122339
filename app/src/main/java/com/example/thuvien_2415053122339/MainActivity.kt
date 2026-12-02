package com.example.thuvien_2415053122339

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.thuvien_2415053122339.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var lastPhieu_2339: PhieuMuon? = null
    private val danhSachMuon_2339 = mutableListOf<PhieuMuon>()
    private var demMa_2339: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.txtSinhVien.text = "Nguyen Dang Thang - 2415053122339 - TH01"
        capNhatTong_2339()

        binding.btnMuon.setOnClickListener {
            muon_2339()
        }
        binding.btnXoa.setOnClickListener {
            xoa_2339()
        }
        binding.btnGiaHan.setOnClickListener { giaHan_2339() }
        binding.btnTra.setOnClickListener { tra_2339() }
    }
    private fun capNhatTong_2339() {
        val soPhieu = danhSachMuon_2339.size
        val tongPhi = danhSachMuon_2339.sumOf { it.phi_2339 }
        binding.txtTong.text = "Đang mượn: $soPhieu phiếu - Phí: $tongPhi đ."
    }
    fun muon_2339() {
        binding.edtTenSach.error = null
        binding.edtSoNgay.error = null
        val tenSachChuan = binding.edtTenSach.text.toString().chuanHoaTen_2339()
        val soNgay = binding.edtSoNgay.text.toString().trim().toIntOrNull()

        var hopLe = true
        if (tenSachChuan.length !in 2..50) {
            binding.edtTenSach.error = "Tên sách phải từ 2 đến 50 ký tự"
            hopLe = false
        }
        if (soNgay == null || soNgay !in 1..30) {
            binding.edtSoNgay.error = "Số ngày mượn phải là số nguyên 1-30"
            hopLe = false
        }
        if (!hopLe) {
            lastPhieu_2339 = null
            binding.txtKetQua.text = ""
            binding.txtMaPhieu.text = ""
            return
        }
        demMa_2339++
        val maMoi = QuyTacMuon_2339.taoMaPhieu_2339(demMa_2339)
        val phiMoi = QuyTacMuon_2339.tinhPhi_2339(soNgay!!)
        val phieuMoi = PhieuMuon(
            maPhieu_2339 = maMoi,
            tenSach_2339 = tenSachChuan,
            soNgay_2339 = soNgay,
            phi_2339 = phiMoi
        )
        danhSachMuon_2339.add(phieuMoi)
        lastPhieu_2339 = phieuMoi
        lastPhieu_2339?.let { item ->
            binding.txtKetQua.text = "Đã lập phiếu: ${item.tenSach_2339}, ${item.soNgay_2339} ngày, phí ${item.phi_2339} đ."
            binding.txtMaPhieu.text = item.maPhieu_2339}
        capNhatTong_2339()
    }
    fun giaHan_2339() {
        val hienTai = lastPhieu_2339
        if (hienTai == null) {
            binding.txtKetQua.text = "Chưa có phiếu để gia hạn"
            return
        }
        val ngayMoi = QuyTacMuon_2339.giaHan_2339(hienTai.soNgay_2339)
        if (ngayMoi == null) {
            binding.txtKetQua.text = "Không thể gia hạn quá 30 ngày"
            return
        }

        val phiMoi = QuyTacMuon_2339.tinhPhi_2339(ngayMoi)
        val phieuCapNhat = hienTai.copy(soNgay_2339 = ngayMoi, phi_2339 = phiMoi)

        val viTri = danhSachMuon_2339.indexOfFirst { it.maPhieu_2339 == hienTai.maPhieu_2339 }
        if (viTri != -1) {
            danhSachMuon_2339[viTri] = phieuCapNhat
        }
        lastPhieu_2339 = phieuCapNhat

        binding.txtKetQua.text = "Đã lập phiếu: ${phieuCapNhat.tenSach_2339}, ${phieuCapNhat.soNgay_2339} ngày, phí ${phieuCapNhat.phi_2339} đ."
        binding.txtMaPhieu.text = phieuCapNhat.maPhieu_2339
        capNhatTong_2339()
    }
    fun tra_2339() {
        val hienTai = lastPhieu_2339
        if (hienTai == null) {
            binding.txtKetQua.text = "Chưa có phiếu để trả"
            return
        }

        val maDaTra = hienTai.maPhieu_2339
        danhSachMuon_2339.removeAll { it.maPhieu_2339 == maDaTra }
        lastPhieu_2339 = null
        binding.txtMaPhieu.text = ""
        binding.txtKetQua.text = "Đã trả phiếu $maDaTra"
        capNhatTong_2339()
    }

    fun xoa_2339() {
        binding.edtTenSach.text.clear()
        binding.edtSoNgay.text.clear()
        binding.edtTenSach.error = null
        binding.edtSoNgay.error = null
        binding.txtKetQua.text = ""
        binding.txtMaPhieu.text = ""
        lastPhieu_2339 = null
        danhSachMuon_2339.clear()
        capNhatTong_2339()
    }
}
