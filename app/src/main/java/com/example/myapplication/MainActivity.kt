package com.example.myapplication.tugas1 // <- Ini alamat barumu yang bener

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R // <- INI KUNCINYA BIAR 'R' GAK MERAH LAGI

class MainActivity : AppCompatActivity() {
// ... (biarkan sisa kode di bawahnya tetap sama)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mengenalkan komponen XML ke Kotlin (FindViewById)
        val etAlas = findViewById<EditText>(R.id.et_alas)
        val etTinggi = findViewById<EditText>(R.id.et_tinggi)
        val btnHitungSegitiga = findViewById<Button>(R.id.btn_hitung_segitiga)
        val tvHasilSegitiga = findViewById<TextView>(R.id.tv_hasil_segitiga)

        val etSisi = findViewById<EditText>(R.id.et_sisi)
        val btnHitungKubus = findViewById<Button>(R.id.btn_hitung_kubus)
        val tvHasilKubus = findViewById<TextView>(R.id.tv_hasil_kubus)

        // Aksi Tombol Hitung Luas Segitiga
        btnHitungSegitiga.setOnClickListener {
            val alasStr = etAlas.text.toString()
            val tinggiStr = etTinggi.text.toString()

            if (alasStr.isNotEmpty() && tinggiStr.isNotEmpty()) {
                val alas = alasStr.toDouble()
                val tinggi = tinggiStr.toDouble()
                val luas = 0.5 * alas * tinggi

                tvHasilSegitiga.text = "Hasil Luas: $luas"

                // Mengirim pesan ke Logcat untuk belajar proses debugging
                Log.d("HitungApp", "Segitiga dihitung: Alas=$alas, Tinggi=$tinggi, Hasil=$luas")
            } else {
                tvHasilSegitiga.text = "Masukkan angka dengan benar!"
            }
        }

        // Aksi Tombol Hitung Volume Kubus
        btnHitungKubus.setOnClickListener {
            val sisiStr = etSisi.text.toString()

            if (sisiStr.isNotEmpty()) {
                val sisi = sisiStr.toDouble()
                val volume = sisi * sisi * sisi

                tvHasilKubus.text = "Hasil Volume: $volume"

                // Mengirim pesan ke Logcat
                Log.d("HitungApp", "Kubus dihitung: Sisi=$sisi, Hasil=$volume")
            } else {
                tvHasilKubus.text = "Masukkan angka dengan benar!"
            }
        }
    }
}