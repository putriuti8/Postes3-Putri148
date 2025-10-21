package com.putri.postes3putri

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.putri.postes3putri.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString()
            val username = binding.etUsername.text.toString()
            val email = binding.etEmail.text.toString()
            val age = binding.etUmur.text.toString()
            val password = binding.etPassword.text.toString()
            val repassword = binding.etRepassword.text.toString()

            // Ambil gender yang dipilih
            val selectedGenderId = binding.rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                ""
            }

            // Validasi input kosong
            if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() ||
                age.isEmpty() || password.isEmpty() || repassword.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi password dan repassword
            if (password != repassword) {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Kirim data ke ResultActivity
            val intent = Intent(this@MainActivity, ResultActivity::class.java)
                .putExtra(ResultActivity.DATA_FULLNAME, fullName)
                .putExtra(ResultActivity.DATA_USERNAME, username)
                .putExtra(ResultActivity.DATA_EMAIL, email)
                .putExtra(ResultActivity.DATA_AGE, age)
                .putExtra(ResultActivity.DATA_GENDER, gender)
                .putExtra(ResultActivity.DATA_PASSWORD, password)

            startActivity(intent)
        }
    }
}
