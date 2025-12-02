package com.valentinosantoso.aplikasipertama

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class TransaksiActivity : AppCompatActivity() {

    private lateinit var etNamaCustomer: EditText

    // Spinners
    private lateinit var spinnerRawon: Spinner
    private lateinit var spinnerSoto: Spinner
    private lateinit var spinnerTeh: Spinner
    private lateinit var spinnerJeruk: Spinner

    // Buttons
    private lateinit var btnRawon: Button
    private lateinit var btnSoto: Button
    private lateinit var btnTeh: Button
    private lateinit var btnJeruk: Button
    private lateinit var btnPesanSekarang: Button

    // Order map
    private val orderMap = mutableMapOf<String, Pair<Int, Int>>() // nama -> (jumlah, harga)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaksi)

        initViews()
        setupSpinners()
        setupButtons()
    }

    private fun initViews() {
        etNamaCustomer = findViewById(R.id.etNamaCustomer)

        spinnerRawon = findViewById(R.id.spinnerRawon)
        spinnerSoto = findViewById(R.id.spinnerSoto)
        spinnerTeh = findViewById(R.id.spinnerTeh)
        spinnerJeruk = findViewById(R.id.spinnerJeruk)

        btnRawon = findViewById(R.id.btnRawon)
        btnSoto = findViewById(R.id.btnSoto)
        btnTeh = findViewById(R.id.btnTeh)
        btnJeruk = findViewById(R.id.btnJeruk)
        btnPesanSekarang = findViewById(R.id.btnPesanSekarang)
    }


    private fun setupSpinners() {
        val jumlahList = (0..10).map { "Item $it" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, jumlahList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerRawon.adapter = adapter
        spinnerSoto.adapter = adapter
        spinnerTeh.adapter = adapter
        spinnerJeruk.adapter = adapter
    }

    private fun setupButtons() {
        btnRawon.setOnClickListener {
            val jumlah = spinnerRawon.selectedItemPosition
            if (jumlah > 0) {
                orderMap["Rawon"] = Pair(jumlah, 20000)
                Toast.makeText(this, "Rawon x$jumlah ditambahkan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Pilih jumlah terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }

        btnSoto.setOnClickListener {
            val jumlah = spinnerSoto.selectedItemPosition
            if (jumlah > 0) {
                orderMap["Timlo"] = Pair(jumlah, 15000)
                Toast.makeText(this, "Timlo x$jumlah ditambahkan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Pilih jumlah terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }

        btnTeh.setOnClickListener {
            val jumlah = spinnerTeh.selectedItemPosition
            if (jumlah > 0) {
                orderMap["Teh"] = Pair(jumlah, 3000)
                Toast.makeText(this, "Teh x$jumlah ditambahkan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Pilih jumlah terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }

        btnJeruk.setOnClickListener {
            val jumlah = spinnerJeruk.selectedItemPosition
            if (jumlah > 0) {
                orderMap["Air Jeruk"] = Pair(jumlah, 5000)
                Toast.makeText(this, "Air Jeruk x$jumlah ditambahkan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Pilih jumlah terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }

        btnPesanSekarang.setOnClickListener {
            val namaCustomer = etNamaCustomer.text.toString()

            if (namaCustomer.isEmpty()) {
                Toast.makeText(this, "Masukkan nama customer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (orderMap.isEmpty()) {
                Toast.makeText(this, "Pilih menu terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            showTransactionNote(namaCustomer)
        }
    }

    private fun showTransactionNote(namaCustomer: String) {
        var total = 0
        val orderDetails = StringBuilder()

        orderMap.forEach { (nama, data) ->
            val jumlah = data.first
            val harga = data.second
            val subtotal = harga * jumlah
            total += subtotal
            orderDetails.append("$nama x$jumlah = Rp ${formatRupiah(subtotal)}\n")
        }

        val message = """
            NOTA TRANSAKSI
            
            Warung Diva
            Nama: $namaCustomer
            
            $orderDetails
            Total: Rp ${formatRupiah(total)}
        """.trimIndent()

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Nota Transaksi")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                resetOrder()
            }
            .show()
    }

    private fun resetOrder() {
        orderMap.clear()
        etNamaCustomer.text.clear()
        spinnerRawon.setSelection(0)
        spinnerSoto.setSelection(0)
        spinnerTeh.setSelection(0)
        spinnerJeruk.setSelection(0)
        Toast.makeText(this, "Pesanan selesai", Toast.LENGTH_SHORT).show()
    }

    private fun formatRupiah(amount: Int): String {
        return String.format("%,d", amount).replace(',', '.')
    }
}