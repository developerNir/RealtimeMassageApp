package com.example.massangertest.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.massangertest.R
import com.example.massangertest.utils.helper.SessionManager

class MassageActivity : AppCompatActivity() {





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_massage)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val userImage = findViewById<ImageView>(R.id.imgUser)
        val userNameTextView = findViewById<TextView>(R.id.txtUserName)
        val backButton = findViewById<ImageButton>(R.id.backBtn)


        // Get data from Intent
        val userId = intent.getStringExtra("userId")
        val userName = intent.getStringExtra("userName")
        val userProfilePic = intent.getStringExtra("userImage")


        userNameTextView.text = userName

        if (!userProfilePic.isNullOrEmpty()){
            Glide.with(this)
                .load(userProfilePic)
                .circleCrop()
                .into(userImage)
        }else{
            userImage.setImageResource(R.drawable.ic_profile) // fallback
        }

// user data ================================================================================
//        val session = SessionManager(this)
//        val userId = session.getUserId()
//        val name = session.getFullName()
//        val email = session.getEmail()
//        val profilePic = session.getProfilePic()
//
//        userNameTextView.text = name
//        if (!profilePic.isNullOrEmpty()) {
//            Glide.with(this)
//                .load(profilePic)
//                .circleCrop()
//                .into(userImage)
//        } else {
//            userImage.setImageResource(R.drawable.ic_profile) // fallback
//        }


        backButton.setOnClickListener {
            startActivity(Intent(this@MassageActivity, HomeActivity::class.java))
        }



    }
}