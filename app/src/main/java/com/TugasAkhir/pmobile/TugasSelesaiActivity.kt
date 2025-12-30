package com.TugasAkhir.pmobile.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.TugasAkhir.pmobile.adapter.TugasSelesaiAdapter
import com.TugasAkhir.pmobile.databinding.ActivityTugasSelesaiBinding
import com.TugasAkhir.pmobile.model.Tugas
import com.TugasAkhir.pmobile.utils.FirebaseUtil

class TugasSelesaiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTugasSelesaiBinding
    private val list = arrayListOf<Tugas>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTugasSelesaiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        loadData()
    }

    private fun loadData() {
        FirebaseUtil.db.collection("tugas")
            .whereEqualTo("selesai", true) // Hanya ambil tugas yang selesai
            .addSnapshotListener { value, _ ->
                list.clear()
                value?.forEach { doc ->
                    val tugas = doc.toObject(Tugas::class.java)
                    tugas.id = doc.id
                    list.add(tugas)
                }

                binding.recyclerView.adapter = TugasSelesaiAdapter(list, this)

                // Tampilkan pesan jika kosong
                if (list.isEmpty()) {
                    binding.tvEmpty.visibility = android.view.View.VISIBLE
                } else {
                    binding.tvEmpty.visibility = android.view.View.GONE
                }
            }
    }
}