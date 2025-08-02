package com.example.loginleaku

import android.content.Intent
import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.widget.GridLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var gridSubjects: GridLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gridSubjects = findViewById(R.id.gridSubjects)

        val subjectTitles = listOf(
            "Matematika",
            "Fisika",
            "Biologi",
            "Bahasa Indonesia",
            "Bahasa Inggris",
            "Ekonomi",
            "Kimia",
            "Pelajaran Lainnya"
        )

        val subjectIcons = listOf(
            R.drawable.kalkulator,
            R.drawable.fisika,
            R.drawable.biologi,
            R.drawable.bahasaindonesia,
            R.drawable.bahasainggris,
            R.drawable.ekonomi,
            R.drawable.kimia,
            R.drawable.pelajaranlainnya
        )

        createSubjectButtons(subjectTitles, subjectIcons)
    }

    private fun createSubjectButtons(titles: List<String>, icons: List<Int>) {
        val margin = dp(6)
        val iconSize = dp(36)
        val boxHeight = dp(100)

        for (i in titles.indices) {
            val btn = MaterialButton(
                this,
                null,
                com.google.android.material.R.attr.materialButtonOutlinedStyle
            ).apply {
                text = titles[i]
                setPadding(dp(6), dp(6), dp(6), dp(6))
                setTextColor(getColor(R.color.textPrimary))

                // Tombol transparan
                setBackgroundColor(android.graphics.Color.TRANSPARENT)
                strokeWidth = 0
                rippleColor = AppCompatResources.getColorStateList(this@MainActivity, R.color.buttonStroke)

                cornerRadius = dp(12)
                gravity = Gravity.CENTER
                contentDescription = titles[i]

                val iconDrawable = AppCompatResources.getDrawable(this@MainActivity, icons[i])
                iconDrawable?.setBounds(0, 0, iconSize, iconSize)
                setCompoundDrawables(null, iconDrawable, null, null)
                compoundDrawablePadding = dp(4)

                // Klik tombol
                setOnClickListener {
                    when (titles[i]) {
                        "Matematika" -> startActivity(Intent(this@MainActivity, MathActivity::class.java))
                        "Fisika" -> startActivity(Intent(this@MainActivity, PhysicsActivity::class.java))
                        "Biologi" -> startActivity(Intent(this@MainActivity, BiologyActivity::class.java))
                        else -> Toast.makeText(this@MainActivity, "Klik $text", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = boxHeight
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(margin, margin, margin, margin)
            }

            gridSubjects.addView(btn, params)
        }
    }

    private fun dp(value: Int): Int = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        value.toFloat(),
        resources.displayMetrics
    ).toInt()
}
