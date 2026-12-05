package com.example.kt03_dieuchuyluotphongmay

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvThe: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtHoTen = findViewById(R.id.edtHoTen)
        edtSoLuot = findViewById(R.id.edtSoLuot)
        btnThem = findViewById(R.id.btnThem)
        txtDangChon = findViewById(R.id.txtDangChon)
        rvThe = findViewById(R.id.rvThe)
        adapter = TheLuotAdapter(danhSachThe) { clickedItem ->
            maTheDangChon = clickedItem.maThe_2230
            capNhatHienThiDangChon(clickedItem)
            moDialogChiTiet(clickedItem.maThe_2230)
        }
        rvThe.layoutManager = LinearLayoutManager(this)
        rvThe.adapter = adapter
        btnThem.setOnClickListener {
            themThe_2230()
        }
    }
    fun themThe_2230() {
        val tenChuanHoa = edtHoTen.text.toString().chuanHoaTen_2230()
        val rawLuot = edtSoLuot.text.toString().trim()
        val soLuot = rawLuot.toIntOrNull()
        var hopLe = true

        if (tenChuanHoa.length !in 2..40) {
            edtHoTen.error = "Họ tên phải từ 2 đến 40 ký tự"
            hopLe = false
        } else {
            edtHoTen.error = null
        }
        val luotHopLe = rawLuot.matches(Regex("^-?\\d+$")) && soLuot != null && soLuot in 1..9
        if (!luotHopLe) {
            edtSoLuot.error = "Lượt gốc phải là số nguyên từ 1 đến 9"
            hopLe = false
        } else {
            edtSoLuot.error = null
        }if (!hopLe) {
            return
        }
        val soLuotHopLe = soLuot!!
        val vietTat = tenChuanHoa.vietTatTen_2230()
        val nhom = QuyTacThe_2230.phanLoai_2230(soLuotHopLe)var maMoi: String
        do {
            boDemMa += 1
            boDemMa += 1
            maMoi = QuyTacThe_2230.taoMaThe_2230(boDemMa)
        } while (danhSachThe.any { it.maThe_2230 == maMoi })
        val theMoi = TheLuot(
            maThe_2230 = maMoi,
            hoTen_2230 = tenChuanHoa,
            soLuot_2230 = soLuotHopLe,
            tenVietTat_2230 = vietTat,
            nhomPhanLoai_2230 = nhom)

        danhSachThe.add(theMoi)
        adapter.notifyItemInserted(danhSachThe.size - 1)
        edtHoTen.text.clear()
        edtSoLuot.text.clear()
        edtHoTen.error = null
        edtSoLuot.error = null
    }private fun capNhatHienThiDangChon(the: TheLuot) {
        txtDangChon.text = "Đang chọn: ${the.maThe_2230} · ${the.hoTen_2230} · ${the.soLuot_2230} lượt"
    }
    private fun moDialogChiTiet(maThe: String) {
        val currentItem = danhSachThe.find { it.maThe_2230 == maThe } ?: return
        val noiDung = """
            Mã thẻ: ${currentItem.maThe_2230}
            Họ tên đầy đủ: ${currentItem.hoTen_2230}
            Số lượt ban đầu: ${currentItem.soLuot_2230}
            Tên viết tắt: ${'$'}{currentItem.tenVietTat_2230}
            Nhóm phân loại: ${'$'}{currentItem.nhomPhanLoai_2230}
        ""${'"'}.trimIndent()
        AlertDialog.Builder(this)
            .setTitle("Chi tiết thẻ ${'$'}{currentItem.maThe_2230}")
            .setMessage(noiDung)
            .setCancelable(false).setPositiveButton("Đóng") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }}
}
}