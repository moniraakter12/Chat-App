package com.example.basicchatappb6

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.basicchatappb6.databinding.ActivitySignInBinding
import com.google.firebase.auth.FirebaseAuth

class SignInActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignInBinding
    private var auth = FirebaseAuth.getInstance()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //intent to signUp activity
        binding.btSignIn.setOnClickListener {
            startActivity(Intent(this, ChatScreenActivity::class.java))
            finish()
        }
            binding.btSignUp.setOnClickListener {
                startActivity(Intent(this, SignUpActivity::class.java))
                finish()
            }


        }
    }