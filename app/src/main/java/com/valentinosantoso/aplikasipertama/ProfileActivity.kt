package com.valentinosantoso.aplikasipertama

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        val tvName: TextView = findViewById(R.id.tvName)
        val tvTitle: TextView = findViewById(R.id.tvTitle)
        val tvDescription: TextView = findViewById(R.id.tvDescription)
        val tvEmail: TextView = findViewById(R.id.tvEmail)
        val tvPhone: TextView = findViewById(R.id.tvPhone)
        val tvInstagram: TextView = findViewById(R.id.tvInstagram)

        // Set data
        tvName.text = "Valentino Santoso"
        tvTitle.text = "SISWA SMKN 6 SURAKARTA"
        tvDescription.text = "Saya adalah seorang siswa di SMKN 6 Surakarta dan mengambil jurusan PPLG dan sekarang adalah tahun ke-2 di sekolah ini."
        tvEmail.text = "valentinosantoso275@gmail.com"
        tvPhone.text = "No : +62-897-4467-878"
        tvInstagram.text = "Instagram : @saya_gavut"
    }
}