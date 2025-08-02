package com.example.loginleaku

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MathActivity : AppCompatActivity() {
    private lateinit var listBab: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_math)

        listBab = findViewById(R.id.listBab)

        // Tambahkan item bab satu per satu
        addBab("1 Sub-bab Gratis", "Fungsi dan invers", R.drawable.gambar_observasi)
        addBab("1 Sub-bab Gratis", "Statistika Terapan", R.drawable.gambar_eksposisi)
        addBab("2 Sub-bab", "Fungsi", R.drawable.gambar_fungsi)
        addBab("3 Sub-bab", "Bilangan Pecahan", R.drawable.gambar_bilangan_pecahan)
    }

    private fun addBab(subBab: String, judul: String, imgRes: Int) {
        val itemView: View = LayoutInflater.from(this).inflate(R.layout.item_bab, listBab, false)

        val txtSubBab: TextView = itemView.findViewById(R.id.txtSubBab)
        val txtJudul: TextView = itemView.findViewById(R.id.txtJudul)
        val imgBab: ImageView = itemView.findViewById(R.id.imgBab)

        txtSubBab.text = subBab
        txtJudul.text = judul
        imgBab.setImageResource(imgRes)

        listBab.addView(itemView)
    }
}