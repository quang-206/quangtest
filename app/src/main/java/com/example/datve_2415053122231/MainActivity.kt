package com.example.datve_2415053122231

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var txtSinhVien: TextView
    private lateinit var edtKhachHang: EditText
    private lateinit var edtSoVe: EditText
    private lateinit var chkVip: CheckBox
    private lateinit var btnTinhTien: Button
    private lateinit var btnXoa: Button
    private lateinit var txtKetQua: TextView
    private lateinit var txtMaVe : TextView

    var veCuoi_2231: VePhim? = null
    private var soThuTu = 0
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        txtSinhVien = findViewById(R.id.txtSinhVien)
        edtKhachHang = findViewById(R.id.edtKhachHang)
        edtSoVe = findViewById(R.id.edtSoVe)
        chkVip = findViewById(R.id.chkVip)
        btnTinhTien = findViewById(R.id.btnTinhTien)
        btnXoa = findViewById(R.id.btnXoa)
        txtKetQua = findViewById(R.id.txtKetQua)
        txtMaVe = findViewById(R.id.txtMaVe)

        btnTinhTien.setOnClickListener {tinhTien_2231()}
        btnXoa.setOnClickListener {xoa_2231()}

    }
    fun tinhTien_2231(){

    }
    private fun baoLoi(msg: String, editText: EditText) {
        veCuoi_2231 = null
        txtKetQua.text = "Lỗi: $msg"
        txtMaVe.text =""
        editText.error = msg
    }
    fun xoa_2231(){
        edtKhachHang.text.clear()
        edtSoVe.text.clear()
        chkVip.isChecked = false
        edtKhachHang.error - null
        edtSoVe.error = null
        txtKetQua.text = ""
        txtMaVe.text =""
        veCuoi_2231 = null
    }
}