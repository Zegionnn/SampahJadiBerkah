package com.example.aplikasisampah
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplikasisampah.adapter.SampahAdapter
import com.example.aplikasisampah.data.AppDatabase
import com.example.aplikasisampah.databinding.ActivityRiwayatBinding
import kotlinx.coroutines.launch

    class RiwayatActivity : AppCompatActivity() {
        private lateinit var binding: ActivityRiwayatBinding
        private lateinit var adapter: SampahAdapter

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityRiwayatBinding.inflate(layoutInflater)
            setContentView(binding.root)

            adapter = SampahAdapter(disableActions = true)

            binding.recyclerView.layoutManager = LinearLayoutManager(this)
            binding.recyclerView.adapter = adapter

            lifecycleScope.launch {
                val data = AppDatabase.getDatabase(this@RiwayatActivity).sampahDao().getConfirmedSampah()
                adapter.submitList(data)
            }
        }
    }
