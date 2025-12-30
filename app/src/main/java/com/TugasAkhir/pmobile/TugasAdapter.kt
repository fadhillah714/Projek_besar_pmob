package com.TugasAkhir.pmobile.adapter

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.TugasAkhir.pmobile.R
import com.TugasAkhir.pmobile.activity.EditTugasActivity
import com.TugasAkhir.pmobile.databinding.ItemTugasBinding
import com.TugasAkhir.pmobile.model.Tugas
import com.TugasAkhir.pmobile.utils.FirebaseUtil

class TugasAdapter(
    private val list: List<Tugas>,
    private val context: Context
) : RecyclerView.Adapter<TugasAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTugasBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTugasBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tugas = list[position]

        holder.binding.tvNamaTugas.text = tugas.namaTugas
        holder.binding.tvDeadline.text = tugas.deadline
        holder.binding.checkboxSelesai.isChecked = false // Selalu false karena hanya tugas aktif

        // Background putih untuk tugas aktif
        holder.binding.cardContainer.setBackgroundColor(
            ContextCompat.getColor(context, R.color.card)
        )

        // Checkbox listener - langsung pindah ke tugas selesai
        holder.binding.checkboxSelesai.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                FirebaseUtil.db.collection("tugas").document(tugas.id)
                    .update("selesai", true)
                    .addOnSuccessListener {
                        Toast.makeText(
                            context,
                            "Tugas selesai! Pindah ke Tugas Selesai",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        }

        // Button Edit - selalu enabled karena hanya tugas aktif
        holder.binding.btnEdit.setOnClickListener {
            val intent = Intent(context, EditTugasActivity::class.java).apply {
                putExtra("TUGAS_ID", tugas.id)
                putExtra("NAMA_TUGAS", tugas.namaTugas)
                putExtra("DEADLINE", tugas.deadline)
                putExtra("DESKRIPSI", tugas.deskripsi)
            }
            context.startActivity(intent)
        }

        // Button Hapus
        holder.binding.btnHapus.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Hapus Tugas")
                .setMessage("Yakin ingin menghapus '${tugas.namaTugas}'?")
                .setPositiveButton("Hapus") { _, _ ->
                    FirebaseUtil.db.collection("tugas").document(tugas.id)
                        .delete()
                        .addOnSuccessListener {
                            Toast.makeText(context, "Tugas dihapus", Toast.LENGTH_SHORT).show()
                        }
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    override fun getItemCount() = list.size
}