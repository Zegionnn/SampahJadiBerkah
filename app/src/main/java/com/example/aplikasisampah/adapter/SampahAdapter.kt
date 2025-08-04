package com.example.aplikasisampah.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aplikasisampah.data.Sampah
import com.example.aplikasisampah.databinding.ItemSampahBinding

class SampahAdapter(
    private val onEdit: ((Sampah) -> Unit)? = null,
    private val onDelete: ((Sampah) -> Unit)? = null,
    private val onConfirm: ((Sampah) -> Unit)? = null,
    private val disableActions: Boolean = false
) : RecyclerView.Adapter<SampahAdapter.SampahViewHolder>() {

    private var sampahList: List<Sampah> = emptyList()

    fun submitList(newList: List<Sampah>) {
        sampahList = newList
        notifyDataSetChanged()
    }

    inner class SampahViewHolder(private val binding: ItemSampahBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(sampah: Sampah) {
            binding.tvJenis.text = "Jenis: ${sampah.jenis}"
            binding.tvBerat.text = "Berat: ${sampah.berat} kg"
            binding.tvTanggal.text = "Tanggal: ${sampah.tanggal}"

            if (disableActions) {
                binding.btnEdit.visibility = View.GONE
                binding.btnDelete.visibility = View.GONE
                binding.btnConfirm.visibility = View.GONE
            } else {
                binding.btnEdit.setOnClickListener { onEdit?.invoke(sampah) }
                binding.btnDelete.setOnClickListener { onDelete?.invoke(sampah) }
                binding.btnConfirm.setOnClickListener { onConfirm?.invoke(sampah) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SampahViewHolder {
        val binding = ItemSampahBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SampahViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SampahViewHolder, position: Int) {
        holder.bind(sampahList[position])
    }

    override fun getItemCount(): Int = sampahList.size
}
