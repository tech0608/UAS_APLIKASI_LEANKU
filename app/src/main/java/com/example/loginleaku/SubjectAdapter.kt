package com.example.loginleaku

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class SubjectAdapter(
    private val items: List<Pair<String, Int>>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<SubjectAdapter.VH>() {

    inner class VH(val btn: MaterialButton) : RecyclerView.ViewHolder(btn)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val button = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_subject_button, parent, false) as MaterialButton
        return VH(button)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val (title, iconRes) = items[position]
        holder.btn.text = title
        holder.btn.setCompoundDrawablesWithIntrinsicBounds(0, iconRes, 0, 0)
        holder.btn.setOnClickListener { onClick(title) }
    }

    override fun getItemCount() = items.size
}