package com.TugasAkhir.pmobile.activity

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.TugasAkhir.pmobile.adapter.JadwalPengaturanAdapter
import com.TugasAkhir.pmobile.databinding.ActivityKelolaJadwalBinding
import com.TugasAkhir.pmobile.model.Jadwal
import com.TugasAkhir.pmobile.utils.FirebaseUtil

class KelolaJadwalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityKelolaJadwalBinding
    private val jadwalList = arrayListOf<Jadwal>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKelolaJadwalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        loadAllJadwal()
    }

    private fun loadAllJadwal() {
        FirebaseUtil.db.collection("jadwal")
            .addSnapshotListener { value, _ ->
                jadwalList.clear()

                value?.forEach { doc ->
                    val jadwal = doc.toObject(Jadwal::class.java)
                    jadwal.id = doc.id
                    jadwalList.add(jadwal)
                }

                // Urutkan berdasarkan hari dan jam
                val hariOrder = mapOf(
                    "Senin" to 1,
                    "Selasa" to 2,
                    "Rabu" to 3,
                    "Kamis" to 4,
                    "Jumat" to 5,
                    "Sabtu" to 6
                )

                jadwalList.sortWith(
                    compareBy<Jadwal> { hariOrder[it.hari] ?: 99 }
                        .thenBy { it.jamMulai }
                )

                if (jadwalList.isEmpty()) {
                    binding.tvEmpty.visibility = View.VISIBLE
                    binding.recyclerView.visibility = View.GONE
                } else {
                    binding.tvEmpty.visibility = View.GONE
                    binding.recyclerView.visibility = View.VISIBLE
                    binding.recyclerView.adapter =
                        JadwalPengaturanAdapter(jadwalList, this)
                }
            }
    }
}
