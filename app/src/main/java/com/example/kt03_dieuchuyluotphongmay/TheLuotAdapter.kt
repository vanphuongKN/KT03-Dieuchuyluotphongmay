package com.example.kt03_dieuchuyluotphongmay
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.TextureView
class TheLuotAdapter(
    private val items: List<TheLuot>,
    private val onItemClick: (TheLuot) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.TheLuotViewHolder>() {
    class TheLuotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDongChinh: TextView = itemView.findViewById(R.id.tvDongChinh)
        val tvDongPhu: TextView = itemView.findViewById(R.id.tvDongPhu)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TheLuotViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_the_luot, parent, false)
        return TheLuotViewHolder(view)
    }
    override fun onBindViewHolder(holder: TheLuotViewHolder, position: Int) {
        val item = items[position]
        holder.tvDongChinh.text = "${item.maThe_2230} · ${item.hoTen_2230} · ${item.soLuot_2230} lượt"
        holder.tvDongPhu.text = "Viết tắt: ${item.tenVietTat_2230} | Nhóm: ${item.nhomPhanLoai_2230}"
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }

}