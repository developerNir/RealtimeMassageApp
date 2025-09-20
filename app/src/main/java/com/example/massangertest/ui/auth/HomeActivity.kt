package com.example.massangertest.ui.auth

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.ViewModelProvider
import com.example.massangertest.R
import com.example.massangertest.data.api.ApiService
import com.example.massangertest.data.repository.AuthRepository
import com.example.massangertest.data.repository.ChatRepository
import com.example.massangertest.utils.helper.SessionManager
import com.example.massangertest.viewmodel.AuthViewModel
import com.example.massangertest.viewmodel.AuthViewModelFactory
import com.example.massangertest.viewmodel.ChatViewModel
import com.example.massangertest.viewmodel.ChatViewModelFactory
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class HomeActivity : AppCompatActivity() {

    // layout variable ====================================================================================
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView

    private lateinit var viewModel: AuthViewModel  // variable = ViewModel

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)


        // initialize ViewModel here 👇
        val repository = AuthRepository()
        viewModel = ViewModelProvider(
            this,
            AuthViewModelFactory(repository, applicationContext)
        )[AuthViewModel::class.java]

//          introduce the layout item ====================================================================
        drawerLayout = findViewById(R.id.main)
        navigationView = findViewById(R.id.navigationView)



//        Handel Drawer Open and = to click icons ===========================================================
        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }


        // Handle drawer item clicks=============================================================================
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_profile -> {
                    Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_logout -> {
                    logoutUser()
                }
                R.id.nav_Delete->{
                    viewModel.logout()
                }
            }
            drawerLayout.closeDrawers()
            true
        }


    }// end of on create method ===============================================================================


    // logout button click to remove the cookies data ========================================================
    private fun logoutUser() {
        // Clear session (SharedPreferences, token, etc.)
        val Session = SessionManager(this)
        Session.clearCookies()

        // Redirect to login
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }


}