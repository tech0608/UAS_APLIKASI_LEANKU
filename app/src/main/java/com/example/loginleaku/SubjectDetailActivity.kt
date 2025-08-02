package com.example.loginleaku

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SubjectDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_detail)

        // Ambil nama subject dari Intent
        val subjectName = intent.getStringExtra("subject_name") ?: "Pelajaran"

        val tvTitle = findViewById<TextView>(R.id.tvSubjectTitle)
        tvTitle.text = subjectName
    }
}