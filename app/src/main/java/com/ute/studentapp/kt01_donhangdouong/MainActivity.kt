package com.ute.studentapp.kt01_donhangdouong
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.PagerAdapter

class MainActivity: AppCompatActivity(){
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var txtDangChon: TextView
    private lateinit var adapter: DonHangAdapter
    private val dsDon = mutableListOf<DonHang>()
    private val demMa = 0
    private val maDangChon: String? = null
    override fun onCreate(saveInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoLuong  = findViewById(R.id.edtSoLuong)
        txtDangChon = findViewById(R.id.txtDangChon)
        val btnThem = findViewById<Button>(R.id.btnThem)
        val rvDon = findViewById<RecyclerView>(R.id.rvDon)
        adapter = DonHangAdapter(dsDon){ item->
            maDangChon = item.maDon_2235
            val hienTai=dsDon.find{it.maDon_2235 == maDangChon}?:return@DonHangAdapter
            val tienGoc = hienTai.soLuong_2235* 10000
            txtDangChon.text = " Dang chon: ${hienTai.maDon_2235}-${hienTai.tenKhach_2235}(${hienTai.soLuong_2235}ly - ${tienGoc}d)"
            AlertDialog.Builder(this)
                .setTitle("Chi tiet don ${hienTai.maDon_2235}")
                    .setMessage(
                        "Ma don:${hienTai.maDon_2235}\n"+
                        "Ten khach:${hienTai.tenKhach_2235}\n"+
                        "Ten viet tat:${hienTai.tenVietTat_2235}\n"+
                        "So luong:${hienTai.soLuong_2235}\n"+
                        "Phan loai:${hienTai.nhomDon_2235}\n"+
                        "Tien goc:${tienGoc}d"
                    )
                .setPositiveButton("Dong",null)
                .show()
        }
        rv.Don.layoutManager = LinearLayoutManager(this)
        rv.Don.adapter = adapter
        btnThem.setOnClicckListener{ themDon_2235()}

    }
    private fun themDon_2235(){
        val tenChuan = edtTenKhach.text.toString().chuanHoaTen_2235()
        if(tenChuan.length !in 2..40){
            edtTenKhach.error = "Ten khach phai tu 2 den 40 ky tu"
            return
        }
        val slStr = edtSoLuong.text.toString().trim()
        val soLuong = slStr.toIntOrNull()
        val nhom = if(soLuong != null) QuyTacDon_2235.phanloai_2235(soLuong) else "Khong hop le"
        if(soLuong == null || nhom == "Khong hop le"){
            edtSoLuong.error = "So ly phai la so nguyen tu 1 den 9"
        }
        edtTenKhach.error = null
        edtSoLuong.error = null
        demMa++
        val ma=QuyTacDon_2235.taoMaDon_2235(demMa)
        val vietTat=tenChuan.vietTatTen_2235()
        dsDon.add(DonHang(ma,tenChuan,soLuong,vietTat,nhom))
        adapter.notifyItemInserted(dsDon.size - 1)
        edtTenKhach.text.clear()
        edtSoLuong.text.clear()
    }
}

