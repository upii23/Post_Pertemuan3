package com.upii.post_pertemuan3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.upii.post_pertemuan3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USER)
        val umur = intent.getStringExtra(DATA_UMUR)
        val email = intent.getStringExtra(DATA_EMAIL)
        val jenisKelamin = intent.getStringExtra(DATA_KELAMIN)

        binding.apply {
            tampilNama.text = "Full Name: $nama"
            tampilUser.text = "Username: $username"
            tampilage.text = "Age: $umur"
            tampilemail.text = "Email: $email"
            tampilJenisKelamin.text = "Gender: $jenisKelamin"
        }
    }
    companion object{
        const val DATA_NAMA = "data_nama"
        const val DATA_USER = "data_user"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_KELAMIN = "data_kelamin"
    }
}
