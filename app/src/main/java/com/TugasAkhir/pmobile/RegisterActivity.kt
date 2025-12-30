package com.TugasAkhir.pmobile

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.TugasAkhir.pmobile.databinding.ActivityRegisterBinding
import com.TugasAkhir.pmobile.utils.FirebaseUtil
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnDaftar.setOnClickListener {
            register()
        }
    }

    private fun register() {
        val name = binding.etFullName.text.toString()
        val email = binding.etEmail.text.toString()
        val pass = binding.etPassword.text.toString()

        FirebaseAuth.getInstance()
            .createUserWithEmailAndPassword(email, pass)
            .addOnSuccessListener {
                val uid = it.user!!.uid
                FirebaseUtil.db.collection("users")
                    .document(uid)
                    .set(
                        mapOf(
                            "name" to name,
                            "email" to email,
                            "photoUrl" to ""
                        )
                    )
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, it.message, Toast.LENGTH_LONG).show()
            }
    }
}
