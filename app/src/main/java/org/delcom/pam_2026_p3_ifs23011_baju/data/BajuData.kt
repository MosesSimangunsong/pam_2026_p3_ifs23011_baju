package org.delcom.pam_2026_p3_ifs23011_baju.data

data class BajuData(
    val nama: String,
    val gambar: Int,
    val deskripsi: String,
    val bahan: String,       // Menggantikan 'manfaat'
    val perawatan: String    // Menggantikan 'efekSamping'
)