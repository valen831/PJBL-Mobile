package com.valentinosantoso.aplikasipertama

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class FormsActivity : AppCompatActivity() {

    private lateinit var etNama: TextInputEditText
    private lateinit var etAlamat: TextInputEditText
    private lateinit var etNoHP: TextInputEditText
    private lateinit var spinnerAgama: Spinner
    private lateinit var rgGender: RadioGroup
    private lateinit var rbLakiLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbMenulis: CheckBox
    private lateinit var cbBerlari: CheckBox
    private lateinit var cbOlahraga: CheckBox
    private lateinit var btnKirim: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        init()
        setupSpinner()
        setupListeners()
    }

    private fun init() {
        etNama = findViewById(R.id.etNama)
        etAlamat = findViewById(R.id.etAlamat)
        etNoHP = findViewById(R.id.etNoHP)
        spinnerAgama = findViewById(R.id.spinnerAgama)
        rgGender = findViewById(R.id.rgGender)
        rbLakiLaki = findViewById(R.id.rbLakiLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        cbMembaca = findViewById(R.id.cbMembaca)
        cbMenulis = findViewById(R.id.cbMenulis)
        cbBerlari = findViewById(R.id.cbBerlari)
        cbOlahraga = findViewById(R.id.cbOlahraga)
        btnKirim = findViewById(R.id.btnKirim)
    }

    private fun setupSpinner() {
        val agamaList = arrayOf(
            "Pilih Agama",
            "Islam",
            "Kristen",
            "Katolik",
            "Hindu",
            "Buddha",
            "Konghucu"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            agamaList
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAgama.adapter = adapter
    }

    private fun setupListeners() {
        // Listener untuk No HP - menampilkan nomor ketika diklik
        etNoHP.setOnClickListener {
            val noHP = etNoHP.text.toString()
            if (noHP.isNotEmpty()) {
                Toast.makeText(this, "No HP: $noHP", Toast.LENGTH_SHORT).show()
            }
        }

        // Listener untuk tombol kirim
        btnKirim.setOnClickListener {
            validateAndSubmit()
        }
    }

    private fun validateAndSubmit() {
        val nama = etNama.text.toString().trim()
        val alamat = etAlamat.text.toString().trim()
        val noHP = etNoHP.text.toString().trim()
        val agama = spinnerAgama.selectedItem.toString()

        // Validasi field kosong
        if (nama.isEmpty()) {
            etNama.error = "Nama harus diisi"
            etNama.requestFocus()
            return
        }

        if (alamat.isEmpty()) {
            etAlamat.error = "Alamat harus diisi"
            etAlamat.requestFocus()
            return
        }

        if (noHP.isEmpty()) {
            etNoHP.error = "No HP harus diisi"
            etNoHP.requestFocus()
            return
        }

        if (agama == "Pilih Agama") {
            Toast.makeText(this, "Pilih agama terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        // Validasi gender
        val selectedGenderId = rgGender.checkedRadioButtonId
        if (selectedGenderId == -1) {
            Toast.makeText(this, "Pilih jenis kelamin terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        val gender = when (selectedGenderId) {
            R.id.rbLakiLaki -> "Laki-laki"
            R.id.rbPerempuan -> "Perempuan"
            else -> ""
        }

        // Mengambil hobi yang dipilih
        val hobiList = mutableListOf<String>()
        if (cbMembaca.isChecked) hobiList.add("Membaca")
        if (cbMenulis.isChecked) hobiList.add("Menulis")
        if (cbBerlari.isChecked) hobiList.add("Berlari")
        if (cbOlahraga.isChecked) hobiList.add("Olahraga")

        val hobi = if (hobiList.isEmpty()) {
            "Tidak ada hobi yang dipilih"
        } else {
            hobiList.joinToString(", ")
        }

        // Menampilkan hasil dalam dialog
        showResultDialog(nama, alamat, noHP, agama, gender, hobi)
    }

    private fun showResultDialog(
        nama: String,
        alamat: String,
        noHP: String,
        agama: String,
        gender: String,
        hobi: String
    ) {
        val message = """
            Nama: $nama
            Alamat: $alamat
            No HP: $noHP
            Agama: $agama
            Jenis Kelamin: $gender
            Hobi: $hobi
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Data Berhasil Dikirim")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                clearForm()
            }
            .show()
    }

    private fun clearForm() {
        etNama.text?.clear()
        etAlamat.text?.clear()
        etNoHP.text?.clear()
        spinnerAgama.setSelection(0)
        rgGender.clearCheck()
        cbMembaca.isChecked = false
        cbMenulis.isChecked = false
        cbBerlari.isChecked = false
        cbOlahraga.isChecked = false
    }
}