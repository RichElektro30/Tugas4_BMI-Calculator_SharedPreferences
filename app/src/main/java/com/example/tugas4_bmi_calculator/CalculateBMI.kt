package com.example.tugas4_bmi_calculator

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CalculateBMI : AppCompatActivity() {

    private lateinit var spf: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculate_bmi)

        spf = getSharedPreferences("dataku", MODE_PRIVATE)
        editor = spf.edit()

// Ambil data. Jika tidak ada, nilainya default 0
        val bb = spf.getInt("sp_berat", 0)
        val tb = spf.getInt("sp_tinggi", 0)

// Hubungkan dengan komponen di layout activity_calculate_bmi.xml
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

// Tampilkan data yang diambil tadi ke kolom input agar user bisa melihatnya
        etWeight.setText(bb.toString())
        etHeight.setText(tb.toString())

        btnCalculate.setOnClickListener {
            val weight = etWeight.text.toString().toFloatOrNull() ?: 0f
            val heightCm = etHeight.text.toString().toFloatOrNull() ?: 0f

            if (weight > 0 && heightCm > 0) {
                // Ubah cm ke meter
                val heightM = heightCm / 100
                val bmi = weight / (heightM * heightM)

                // Tampilkan hasilnya ke layar (kita buat fungsinya di bawah)
                displayResult(bmi)

                // Simpan perubahan ke SP jika user mengubah angka di halaman ini
                editor.putInt("sp_berat", weight.toInt())
                editor.putInt("sp_tinggi", heightCm.toInt())
                editor.putFloat("sp_bmi", bmi) // Simpan juga hasil skor BMI-nya
                editor.commit() // WAJIB: Agar data benar-benar tersimpan!
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun displayResult(bmi: Float) {
        val tvIndex = findViewById<TextView>(R.id.tvIndex)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvInfo = findViewById<TextView>(R.id.tvInfo)

        tvIndex.text = String.format("%.2f", bmi) // Menampilkan 2 angka di belakang koma

        // Logika kategori berdasarkan Wikipedia
        when {
            bmi < 18.5 -> {
                tvResult.text = "Underweight"
                tvResult.setTextColor(resources.getColor(R.color.under_weight))
            }
            bmi in 18.5..24.9 -> {
                tvResult.text = "Normal"
                tvResult.setTextColor(resources.getColor(R.color.normal))
            }
            bmi in 25.0..29.9 -> {
                tvResult.text = "Overweight"
                tvResult.setTextColor(resources.getColor(R.color.over_weight))
            }
            else -> {
                tvResult.text = "Obese"
                tvResult.setTextColor(resources.getColor(R.color.obese))
            }
        }
        tvInfo.text = "(Normal range is 18.5 - 24.9)"
    }
}