package com.example.tugas4_bmi_calculator

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var spf: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        spf = getSharedPreferences("dataku", MODE_PRIVATE)
        editor = spf.edit()

        // Referensi komponen dari layout
        val etName = findViewById<EditText>(R.id.etName)
        val etMainWeight = findViewById<EditText>(R.id.etMainWeight)
        val etMainHeight = findViewById<EditText>(R.id.etMainHeight)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnGoToCalculate = findViewById<Button>(R.id.btnGoToCalculate)

        btnSave.setOnClickListener {
            val nama = etName.text.toString()
            val berat = etMainWeight.text.toString().toIntOrNull() ?: 0
            val tinggi = etMainHeight.text.toString().toIntOrNull() ?: 0

            // Menggunakan SharedPreferences.Editor untuk menyimpan data
            editor.apply {
                putString("sp_nama", nama) // Menyimpan string nama
                putInt("sp_berat", berat)  // Menyimpan integer berat badan
                putInt("sp_tinggi", tinggi) // Menyimpan integer tinggi badan
                commit() // Fungsi sangat penting untuk memastikan data tersimpan
            }

            // Memberikan feedback singkat
            android.widget.Toast.makeText(this, "Data $nama Berhasil Disimpan", android.widget.Toast.LENGTH_SHORT).show()
        }

        btnGoToCalculate.setOnClickListener {
            // Intent untuk berpindah activity
            val intent = Intent(this, CalculateBMI::class.java)
            startActivity(intent) // User diarahkan ke tampilan kalkulasi BMI
        }

        val tvMainBMI = findViewById<TextView>(R.id.tvMainBMI)
        // Ambil nilai BMI dari SP, default 0.0 jika belum ada
        val hasilBmi = spf.getFloat("sp_bmi", 0f)

        if (hasilBmi > 0f) {
            tvMainBMI.text = "BMI Terakhir Anda: ${String.format("%.2f", hasilBmi)}"
        }
    }

    override fun onResume() {
        super.onResume()
        // Kode ini akan jalan setiap kali user kembali ke halaman ini
        val tvMainBMI = findViewById<TextView>(R.id.tvMainBMI)
        val hasilBmi = spf.getFloat("sp_bmi", 0f)

        if (hasilBmi > 0f) {
            tvMainBMI.text = "BMI Terakhir: ${String.format("%.2f", hasilBmi)}"
        }
    }
}