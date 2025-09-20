package com.example.massangertest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.massangertest.data.repository.AuthRepository
import com.example.massangertest.viewmodel.AuthViewModel

class MainActivity : AppCompatActivity() {


    private lateinit var viewModel: AuthViewModel



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        val repo = AuthRepository()
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AuthViewModel(repo, this@MainActivity) as T
            }
        })[AuthViewModel::class.java]

        val fullNameEt = findViewById<EditText>(R.id.etFullName)
        val emailEt = findViewById<EditText>(R.id.etEmail)
        val passwordEt = findViewById<EditText>(R.id.etPassword)
        val signupBtn = findViewById<Button>(R.id.btnSignup)

        signupBtn.setOnClickListener {
            val name = fullNameEt.text.toString()
            val email = emailEt.text.toString()
            val pass = passwordEt.text.toString()

            viewModel.signup(name, email, pass)
        }

        viewModel.signupResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Signup successful: ${it.fullName}", Toast.LENGTH_SHORT).show()
                // Navigate to login or home
            }.onFailure {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }









    }// end of on create method =====================================================================================
}





