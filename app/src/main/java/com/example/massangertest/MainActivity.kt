package com.example.massangertest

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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.massangertest.data.repository.AuthRepository
import com.example.massangertest.ui.auth.HomeActivity
import com.example.massangertest.ui.auth.LoginActivity
import com.example.massangertest.utils.helper.SessionManager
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
        val loginPageBtn = findViewById<TextView>(R.id.loginPageBtn)

        signupBtn.setOnClickListener {
            val name = fullNameEt.text.toString()
            val email = emailEt.text.toString()
            val pass = passwordEt.text.toString()

            viewModel.signup(name, email, pass)
        }






//        login page ==================================================
        loginPageBtn.setOnClickListener {
            val myIntent = Intent(this@MainActivity, LoginActivity::class.java)
            startActivity(myIntent)
        }

        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val savedUserId = prefs.getString("user_id", null)



        viewModel.signupResult.observe(this) { result ->
            result.onSuccess { user ->
                Toast.makeText(this, "Signup successful: ${user.fullName}", Toast.LENGTH_SHORT).show()

                val session = SessionManager(this)
                session.saveUser(user)

                // Navigate to home
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }.onFailure {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }

//
//        viewModel.signupResult.observe(this) { result ->
//            result.onSuccess {
//                Toast.makeText(this, "Signup successful: ${it.fullName}", Toast.LENGTH_SHORT).show()
//                // Navigate to login or home
//                startActivity(Intent(this, HomeActivity::class.java))
//                finish()
//            }.onFailure {
//                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
//            }
//        }




// cookies if exist then go to the massage activity ===============================================================
        val session = SessionManager(this)

        when {
            session.isFirstTime() -> {
                // First launch → onboarding
//                startActivity(Intent(this, OnboardingActivity::class.java))
                session.setFirstTime(false) // mark as visited
            }
            session.isLoggedIn() -> {
                // Already logged in → main
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
            else -> {
                // Not logged in → login
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }




//        if (session.isLoggedIn()) {
//            // Cookies exist → go to MainActivity
//            startActivity(Intent(this, HomeActivity::class.java))
//            finish()
//        }else{
//            startActivity(Intent(this, LoginActivity::class.java))
//            finish()
//        }

     // Kill Splash so user can’t go back here








    }// end of on create method =====================================================================================
}





