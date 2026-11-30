package com.example.datve_2415053122231

object QuyTacVe_2231 {
    fun taoMaVe_2231(soThuTu: Int): String = "V$soThuTu"
    fun tinhTien_2231(soVe: Int, laVip: Boolean): Int {
            val donGia = if (laVip) 70000 else 50000
        return soVe * donGia
    }
}