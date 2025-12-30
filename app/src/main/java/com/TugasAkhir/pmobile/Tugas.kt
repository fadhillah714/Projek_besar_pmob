package com.TugasAkhir.pmobile.model

data class Tugas(
    var id: String = "",
    val namaTugas: String = "",
    val deadline: String = "",
    val deskripsi: String = "",
    var selesai: Boolean = false
)