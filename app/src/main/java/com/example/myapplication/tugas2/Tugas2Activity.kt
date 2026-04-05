package com.example.myapplication.tugas2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityTugas2Binding

class Tugas2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityTugas2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setup ViewBinding
        binding = ActivityTugas2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Kalo tombol di-klik
        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                // Pindah ke halaman Welcome
                val intent = Intent(this, WelcomeActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Isi username sama passwordnya dulu bro!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}