package com.TugasAkhir.pmobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.TugasAkhir.pmobile.databinding.ActivityPengaturanBinding
import com.google.firebase.auth.FirebaseAuth

class PengaturanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPengaturanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPengaturanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.menuEditNama.setOnClickListener {
            startActivity(Intent(this, EditNamaActivity::class.java))
        }

        binding.menuEditProfil.setOnClickListener {
            startActivity(Intent(this, EditProfilActivity::class.java))
        }

        binding.menuKelolaJadwal.setOnClickListener {
            startActivity(
                Intent(this, com.TugasAkhir.pmobile.activity.EditJadwalActivity::class.java)
            )
        }

        binding.menuLogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
