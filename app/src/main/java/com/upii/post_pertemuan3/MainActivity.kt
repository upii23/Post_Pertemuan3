package com.upii.post_pertemuan3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.upii.post_pertemuan3.ResultActivity.Companion.DATA_EMAIL
import com.upii.post_pertemuan3.ResultActivity.Companion.DATA_KELAMIN
import com.upii.post_pertemuan3.ResultActivity.Companion.DATA_NAMA
import com.upii.post_pertemuan3.ResultActivity.Companion.DATA_UMUR
import com.upii.post_pertemuan3.ResultActivity.Companion.DATA_USER
import com.upii.post_pertemuan3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var jk = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = isinama.text.toString()
                val username = isiuser.text.toString()
                val age = isiumur.text.toString()
                val email = isiemail.text.toString()
                val password = pass.text.toString()
                val confpassword = confpass.text.toString()

                if (rdb1.isChecked) {
                    jk = "Laki-laki"
                } else if (rdb2.isChecked) {
                    jk = "Perempuan"
                }

                if (nama.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confpassword.isEmpty() || jk.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Data harus diisi semua!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                if (password != confpassword) {
                    confpass.error = "Password not matching!"
                    Toast.makeText(this@MainActivity, "Password not matching!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                Toast.makeText(this@MainActivity, "Data berhasil dibuat!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                    .putExtra(DATA_NAMA, nama)
                    .putExtra(DATA_USER, username)
                    .putExtra(DATA_UMUR, age)
                    .putExtra(DATA_EMAIL, email)
                    .putExtra(DATA_KELAMIN, jk)
                startActivity(intent)
            }
        }
    }
}