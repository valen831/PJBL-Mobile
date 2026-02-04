package com.valentinosantoso.aplikasipertama

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CardActivity : AppCompatActivity() {

    // Deklarasi variabel
    private lateinit var cardForms: LinearLayout
    private lateinit var cardTransaksi: LinearLayout
    private lateinit var cardKalkulator: LinearLayout
    private lateinit var cardKonversiSuhu: LinearLayout
    private lateinit var cardProfile: LinearLayout
    private lateinit var cardExit: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        loadLayout()
    }

    // TAMBAHKAN METHOD INI - untuk handle perubahan orientasi
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        // Reload layout saat orientasi berubah
        loadLayout()
    }

    // METHOD BARU - untuk load layout dan setup
    private fun loadLayout() {
        setContentView(R.layout.activity_card)

        // WindowInsets listener
        findViewById<View?>(R.id.linear)?.let { view ->
            ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        init()
        setupListeners()
    }

    private fun init() {
        cardForms = findViewById(R.id.Forms)
        cardTransaksi = findViewById(R.id.Transaksi)
        cardKalkulator = findViewById(R.id.Kalkulator)
        cardKonversiSuhu = findViewById(R.id.KonversiSuhu)
        cardProfile = findViewById(R.id.Profile)
        cardExit = findViewById(R.id.Exit)
    }

    private fun setupListeners() {
        cardForms.setOnClickListener {
            val intent = Intent(this, FormsActivity::class.java)
            startActivity(intent)
        }

        cardTransaksi.setOnClickListener {
            val intent = Intent(this, TransaksiActivity::class.java)
            startActivity(intent)
        }

        cardKalkulator.setOnClickListener {
            val intent = Intent(this, KalkulatorActivity::class.java)
            startActivity(intent)
        }

        cardKonversiSuhu.setOnClickListener {
            val intent = Intent(this, KonversiSuhuActivity::class.java)
            startActivity(intent)
        }

        cardProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        cardExit.setOnClickListener {
            Toast.makeText(this, "Keluar aplikasi", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}