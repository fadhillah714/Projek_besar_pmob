package com.TugasAkhir.pmobile

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.TugasAkhir.pmobile.databinding.ActivityEditNamaBinding
import com.TugasAkhir.pmobile.utils.FirebaseUtil
import com.google.firebase.auth.FirebaseAuth

class EditNamaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditNamaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditNamaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            if (nama.isEmpty()) return@setOnClickListener

            val uid = FirebaseAuth.getInstance().currentUser!!.uid

            FirebaseUtil.db.collection("users")
                .document(uid)
                .update("name", nama)
                .addOnSuccessListener {
                    Toast.makeText(this, "Nama diperbarui", Toast.LENGTH_SHORT).show()
                    finish()
                }
        }
    }
}
