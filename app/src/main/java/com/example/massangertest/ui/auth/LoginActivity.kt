package com.example.massangertest.ui.auth

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.massangertest.MainActivity
import com.example.massangertest.R
import com.example.massangertest.data.api.ApiService
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.repository.AuthRepository
import com.example.massangertest.viewmodel.AuthViewModel
import com.example.massangertest.viewmodel.AuthViewModelFactory

class LoginActivity : AppCompatActivity() {


    private lateinit var viewModel: AuthViewModel


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        // 🔹 Setup Repository & ViewModel
        val repository = AuthRepository()
        viewModel = ViewModelProvider(
            this,
            AuthViewModelFactory(repository, applicationContext)
        )[AuthViewModel::class.java]

        // 🔹 Views
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val signPageButText = findViewById<TextView>(R.id.signPageBtn);

        // 🔹 If already logged in, skip login screen
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val savedUserId = prefs.getString("user_id", null)
        if (savedUserId != null) {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
            return
        }





        // 🔹 Button click
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email and password are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.login(email, password)
        }

        // 🔹 Observe login result
        viewModel.loginResult.observe(this) { user ->
            if (user != null) {
                Toast.makeText(this, "Welcome ${user.fullName}", Toast.LENGTH_SHORT).show()

                // ✅ Save user session
                prefs.edit()
                    .putString("user_id", user._id)
                    .putString("fullName", user.fullName)
                    .putString("email", user.email)
                    .putString("profilePic", user.profilePic ?: "")
                    .apply()

                // ✅ Redirect to Home
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Login failed! Check credentials", Toast.LENGTH_SHORT).show()
            }
        }


// to going to sign up page don't have a accounts ======================================================
        signPageButText.setOnClickListener {
            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
            finish()
        }


    }
}