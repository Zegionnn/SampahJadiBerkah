package com.example.aplikasisampah
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aplikasisampah.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {
        private lateinit var binding: ActivityDashboardBinding

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityDashboardBinding.inflate(layoutInflater)
            setContentView(binding.root)

            binding.btnInput.setOnClickListener {
                startActivity(Intent(this, InputActivity::class.java))
            }

            binding.btnRiwayat.setOnClickListener {
                startActivity(Intent(this, RiwayatActivity::class.java))
            }
        }
    }

