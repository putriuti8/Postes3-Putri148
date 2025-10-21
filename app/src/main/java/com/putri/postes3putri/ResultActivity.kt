package com.putri.postes3putri

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.putri.postes3putri.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra(DATA_FULLNAME)
        val username = intent.getStringExtra(DATA_USERNAME)
        val email = intent.getStringExtra(DATA_EMAIL)
        val age = intent.getStringExtra(DATA_AGE)
        val gender = intent.getStringExtra(DATA_GENDER)
        val password = intent.getStringExtra(DATA_PASSWORD)

        binding.apply {
            tvHeader2.text = "REGISTRASI BERHASIL"

            tvResult.text = """
                Nama Lengkap:
                $fullName
                
                Username:
                $username
                
                Email:
                $email
                
                Umur: 
                $age
                
                Jenis Kelamin: 
                $gender
                
                Selamat Anda Berhasil Masuk😎😎😎😎😎
            """.trimIndent()

            // Ubah warna latar sesuai gender
            when (gender) {
                "Laki-laki" -> tvResult.setBackgroundColor(Color.GRAY)
                "Perempuan" -> tvResult.setBackgroundColor(Color.MAGENTA)
                else -> tvResult.setBackgroundColor(Color.LTGRAY)
            }
        }
    }

    companion object {
        const val DATA_FULLNAME = "fullName"
        const val DATA_USERNAME = "username"
        const val DATA_EMAIL = "email"
        const val DATA_AGE = "age"
        const val DATA_GENDER = "gender"
        const val DATA_PASSWORD = "password"
    }
}
