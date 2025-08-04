package com.example.aplikasisampah

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplikasisampah.adapter.SampahAdapter
import com.example.aplikasisampah.data.AppDatabase
import com.example.aplikasisampah.data.Sampah
import com.example.aplikasisampah.databinding.ActivityInputBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class InputActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInputBinding
    private lateinit var adapter: SampahAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInputBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getDatabase(this)
        adapter = SampahAdapter(
            onEdit = { sampah ->
                binding.etJenis.setText(sampah.jenis)
                binding.etBerat.setText(sampah.berat.toString())
                lifecycleScope.launch {
                    db.sampahDao().delete(sampah)
                    loadData()
                }
            },
            onDelete = { sampah ->
                lifecycleScope.launch {
                    db.sampahDao().delete(sampah)
                    loadData()
                }
            },
            onConfirm = { sampah ->
                lifecycleScope.launch {
                    db.sampahDao().update(sampah.copy(dikonfirmasi = true))
                    loadData()
                }
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.btnTambah.setOnClickListener {
            val jenis = binding.etJenis.text.toString()
            val berat = binding.etBerat.text.toString().toDoubleOrNull() ?: 0.0
            val tanggal = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

            val newSampah = Sampah(jenis = jenis, berat = berat, tanggal = tanggal)
            lifecycleScope.launch {
                db.sampahDao().insert(newSampah)
                loadData()
                binding.etJenis.text.clear()
                binding.etBerat.text.clear()
            }
        }

        loadData()
    }

    private fun loadData() {
        lifecycleScope.launch {
            val data = AppDatabase.getDatabase(this@InputActivity).sampahDao().getPendingSampah()
            adapter.submitList(data)
        }
    }
}
