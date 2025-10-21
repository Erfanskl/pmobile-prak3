package com.erfan.prak3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.erfan.prak3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val age = intent.getStringExtra("age")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")

        binding.tvFullName.text = fullName
        binding.tvUsername.text = username
        binding.tvAge.text = age
        binding.tvEmail.text = email
        binding.tvGender.text = gender
    }
}
