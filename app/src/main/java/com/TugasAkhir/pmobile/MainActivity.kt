package com.TugasAkhir.pmobile.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.TugasAkhir.pmobile.PengaturanActivity
import com.TugasAkhir.pmobile.databinding.ActivityMainBinding
import com.TugasAkhir.pmobile.utils.FirebaseUtil
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        listenUserName()

        binding.navPengaturan.setOnClickListener {
            startActivity(Intent(this, PengaturanActivity::class.java))
        }
    }

    private fun listenUserName() {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        FirebaseUtil.db.collection("users")
            .document(uid)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null && snapshot.exists()) {
                    binding.tvNamaUser.text =
                        snapshot.getString("name") ?: "Nama Pengguna"
                }
            }
    }
}
