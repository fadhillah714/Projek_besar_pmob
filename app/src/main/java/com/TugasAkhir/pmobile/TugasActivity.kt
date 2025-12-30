package com.TugasAkhir.pmobile.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.TugasAkhir.pmobile.adapter.TugasAdapter
import com.TugasAkhir.pmobile.databinding.ActivityTugasBinding
import com.TugasAkhir.pmobile.model.Tugas
import com.TugasAkhir.pmobile.utils.FirebaseUtil

class TugasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTugasBinding
    private val list = arrayListOf<Tugas>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTugasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        loadData()
    }

    private fun loadData() {
        FirebaseUtil.db.collection("tugas")
            .whereEqualTo("selesai", false) // Hanya tampilkan tugas yang belum selesai
            .addSnapshotListener { value, _ ->
                list.clear()
                value?.forEach { doc ->
                    val tugas = doc.toObject(Tugas::class.java)
                    tugas.id = doc.id
                    list.add(tugas)
                }

                binding.recyclerView.adapter = TugasAdapter(list, this)
            }
    }
}