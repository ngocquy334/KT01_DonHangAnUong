package com.ute.studentapp.kt01_donhangdouong

data class DonHang (
    val maDonHang_2235: String,
    val tenKhach_2235:String,
    val soLuong_2235:Int,
    val tenVietTat_2235:String,
    val nhomDon_2235:String
)
fun String.chuanHoaTen_2235():String = this.trim()
fun String.vietTatTen_2235():String{
    val s =this.trim()
    if (s.isEmpty())return ""
    return  s.split(Regex("\\s+")).joinToString(""){it[0].uppercase()}
}
object QuyTacDon_2235 {
    fun taoMaDon_2235(soThuTu:Int):String = String.format("%02d",soThuTu)
    fun phanLoai_2235(soLuong: Int): String = when(soLuong){
        in 1..3->"Don nho"
        in 4..6->"Don vua"
        in 7..9->"Don lon"
        else ->"Khong hop le"
    }
}