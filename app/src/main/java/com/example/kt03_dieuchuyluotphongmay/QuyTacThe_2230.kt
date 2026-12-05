package com.example.kt03_dieuchuyluotphongmay



fun String.chuanHoaTen_2230(): String = this.trim()

fun String.vietTatTen_2230(): String {
    fun String.vietTatTen_2230(): String {
        val trimmed = this.trim()
        if (trimmed.isEmpty()) return ""
        return trimmed
            .split(Regex("\\s+"))
            .filter { it.isNotEmpty() }
            .joinToString(separator = "") { word ->
                word.first().uppercase()
            }
    }
}
    object QuyTacThe_2230 {
        fun taoMaThe_2230(soThuTu: Int): String = "T$soThuTu"
        fun phanLoai_2230(soLuong: Int): String = when (soLuong) {
            in 1..3 -> "Ít lượt"
            in 4..6 -> "Vừa lượt"
            in 7..9 -> "Nhiều lượt"
            else -> "Không hợp lệ"
        }
    }