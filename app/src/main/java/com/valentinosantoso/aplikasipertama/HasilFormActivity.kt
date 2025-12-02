package com.valentinosantoso.aplikasipertama

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HasilFormActivity : AppCompatActivity() {

    private lateinit var tvNamaHasil: TextView
    private lateinit var tvAlamatHasil: TextView
    private lateinit var tvNoHPHasil: TextView
    private lateinit var tvAgamaHasil: TextView
    private lateinit var tvGenderHasil: TextView
    private lateinit var tvHobiHasil: TextView
    private lateinit var btnCallHP: Button
    private lateinit var btnKembali: Button
    private lateinit var btnSelesai: Button

    private var noHP: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil_form)

        init()
        getDataFromIntent()
        setupListeners()
    }

    private fun init() {
        tvNamaHasil = findViewById(R.id.tvNamaHasil)
        tvAlamatHasil = findViewById(R.id.tvAlamatHasil)
        tvNoHPHasil = findViewById(R.id.tvNoHPHasil)
        tvAgamaHasil = findViewById(R.id.tvAgamaHasil)
        tvGenderHasil = findViewById(R.id.tvGenderHasil)
        tvHobiHasil = findViewById(R.id.tvHobiHasil)
        btnCallHP = findViewById(R.id.btnCallHP)
        btnKembali = findViewById(R.id.btnKembali)
        btnSelesai = findViewById(R.id.btnSelesai)
    }

    private fun getDataFromIntent() {
        val nama = intent.getStringExtra("NAMA") ?: "-"
        val alamat = intent.getStringExtra("ALAMAT") ?: "-"
        noHP = intent.getStringExtra("NO_HP") ?: "-"
        val agama = intent.getStringExtra("AGAMA") ?: "-"
        val gender = intent.getStringExtra("GENDER") ?: "-"
        val hobi = intent.getStringExtra("HOBI") ?: "-"

        tvNamaHasil.text = nama
        tvAlamatHasil.text = alamat
        tvNoHPHasil.text = noHP
        tvAgamaHasil.text = agama
        tvGenderHasil.text = gender
        tvHobiHasil.text = hobi
    }

    private fun setupListeners() {
        btnCallHP.setOnClickListener {
            if (noHP.isNotEmpty() && noHP != "-") {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$noHP")
                }
                try {
                    startActivity(intent)
                } catch (e: Exception) {
                    Toast.makeText(this, "Tidak dapat membuka aplikasi telepon", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Nomor HP tidak tersedia", Toast.LENGTH_SHORT).show()
            }
        }

        btnKembali.setOnClickListener {
            finish()
        }

        btnSelesai.setOnClickListener {
            val intent = Intent(this, CardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}