package com.example.aplikasisampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BerandaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_beranda) // ✅ perbaikan di sini

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Button Input Sampah
        val btnInfo = findViewById<Button>(R.id.btnInfo)
        btnInfo.setOnClickListener {
            startActivity(Intent(this, InfoActivity::class.java))
        }

        // Button Input Sampah
        val btnInput = findViewById<Button>(R.id.btnInput)
        btnInput.setOnClickListener {
            startActivity(Intent(this, InputActivity::class.java))
        }

        // Button Riwayat
        val btnRiwayat = findViewById<Button>(R.id.btnRiwayat)
        btnRiwayat.setOnClickListener {
            startActivity(Intent(this, RiwayatActivity::class.java))
        }
    }
}
