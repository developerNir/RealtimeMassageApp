package com.example.massangertest.ui.auth

import android.R.attr.bitmap
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.massangertest.R
import com.example.massangertest.data.api.ApiService
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.user.UpdateProfileRequest
import com.example.massangertest.data.model.user.UserResponse
import com.example.massangertest.data.repository.AuthRepository
import com.example.massangertest.data.repository.ChatRepository
import com.example.massangertest.ui.fragment.ChatFragment
import com.example.massangertest.ui.fragment.Contract
import com.example.massangertest.utils.adapter.ContactsAdapter
import com.example.massangertest.utils.cookies.CookieManager
import com.example.massangertest.utils.helper.SessionManager
import com.example.massangertest.viewmodel.AuthViewModel
import com.example.massangertest.viewmodel.AuthViewModelFactory
import com.example.massangertest.viewmodel.ChatViewModel
import com.example.massangertest.viewmodel.ChatViewModelFactory
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.ByteArrayOutputStream

class HomeActivity : AppCompatActivity() {

    // layout variable ====================================================================================
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView

    private val PICK_IMAGE_REQUEST = 1

    private lateinit var viewModel: AuthViewModel  // variable = ViewModel

    var jwtToken = ""

//    private val viewModelChat: ChatViewModel by viewModels {
//        val repo = ChatRepository(this)
//        object : androidx.lifecycle.ViewModelProvider.Factory {
//            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
//                return ChatViewModel(repo) as T
//            }
//        }
//    }



    //    show Contract on recycler view ===================================
private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactsAdapter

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


        // ✅ Get Header view from navigationView
        val headerView = navigationView.getHeaderView(0)
        val headerImage = headerView.findViewById<ImageView>(R.id.imgProfile)
        val headerName = headerView.findViewById<TextView>(R.id.txtName)
        val headerEmail = headerView.findViewById<TextView>(R.id.txtEmail)





//        val displayCookies = findViewById<TextView>(R.id.desplayText)

//        val pref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
//        val cookies = pref.getStringSet("jwt_token", emptySet())
//  val prefsmy = getSharedPreferences("cookie_prefs", Context.MODE_PRIVATE)
//        val cookies = prefsmy.getStringSet("cookies", emptySet())

//        displayCookies.text = cookies?.joinToString("\n") ?: "No cookies found"


        val cookisManager = CookieManager

        jwtToken = cookisManager.getCookies(this).toString()

        val displayCookies = findViewById<TextView>(R.id.desplayText)
        displayCookies.text = jwtToken ?: "No token found"




        // ✅ Read data from SharedPreferences
//        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
//        val name = prefs.getString("fullName", "Guest")
//        val email = prefs.getString("email", "No Email")
//        val profilePic = prefs.getString("profilePic", null)

        val session = SessionManager(this)
        val name = session.getFullName()
        val email = session.getEmail()
        val profilePic = session.getProfilePic()

        // ✅ Set values
        headerName.text = name
        headerEmail.text = email


//        headerName.text = name
//        headerEmail.text = email

        if (!profilePic.isNullOrEmpty()) {
            Glide.with(this)
                .load(profilePic)
                .circleCrop()
                .into(headerImage)
        } else {
            headerImage.setImageResource(R.drawable.ic_profile) // fallback
        }






        // Click → open image picker
        // ✅ Pick image
        headerImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        // ✅ Observe profile update
//        lifecycleScope.launchWhenStarted {
//            viewModel.updateProfileResult.collect { response ->
//                response?.let {
//                    if (it.isSuccessful) {
//                        val updatedUser = it.body()
//                        Toast.makeText(this@HomeActivity, "Profile updated!", Toast.LENGTH_SHORT).show()
//
//                        // Update header
//                        Glide.with(this@HomeActivity)
//                            .load(updatedUser?.profilePic)
//                            .circleCrop()
//                            .into(headerImage)
//
//                        // Save updated info to prefs
//                        updatedUser?.let { user ->
//                            session.saveUser(user)
//                        }
//                    } else {
//                        Toast.makeText(this@HomeActivity, "Update failed: ${it.message()}", Toast.LENGTH_SHORT).show()
//                    }
//                }
//            }
//        }







//        val base64Image = "data:image/png;base64,iVBORw0K..." // convert selected image to Base64
//
//        viewModel.updateProfile(jwtToken, base64Image)
//
//        viewModel.user.observe(this) { updatedUser ->
//            Log.d("UpdateProfile", "Profile updated: ${updatedUser.profilePic}")
//        }
//



//        Handel Drawer Open and = to click icons ===========================================================
        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }


        replaceFragment(ChatFragment(), R.id.frameLayoutReplce)

        // Handle drawer item clicks=============================================================================
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_profile -> {
                    Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
                }R.id.nav_chat->{
                // Example: replace current fragment with ChatFragment
                replaceFragment(ChatFragment(), R.id.frameLayoutReplce)

            }R.id.nav_contract->{
                // Example: replace current fragment with ChatFragment
                replaceFragment(Contract(), R.id.frameLayoutReplce)

            }
                R.id.nav_logout -> {
                    logoutUser()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
                R.id.nav_Delete->{
                    viewModel.logout()
                }
            }
            drawerLayout.closeDrawers()
            true
        }


//        contract api call =====================================================================

//        ChatviewModel = ViewModelProvider(this, ChatViewModelFactory(this))[ChatViewModel::class.java]
//
//        // Fetch all contacts
//        ChatviewModel.fetchContacts()
//
//        // Observe contacts
//        ChatviewModel.contacts.observe(this) { contacts ->
//            // update your RecyclerView adapter
//            contacts.forEach {
//                Log.d("ChatActivity", "Contact: ${it.fullName} (${it.email})")
//            }
//        }

        // Load jwt token from SharedPreferences (saved after login)

        recyclerView = findViewById(R.id.recyclerAllUsers)
        adapter = ContactsAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Observe LiveData
//        viewModelChat.contacts.observe(this, Observer { contacts ->
//            Log.d("HomeActivity", "✅ Contacts list: $contacts")
//
//        })
//







//        if (displayCookies != null) {
//            viewModelChat.fetchContacts(jwtToken)
//        } else {
//            Log.e("HomeActivity", "❌ No JWT token found")
//        }
//
//        // Observe contacts
//        viewModelChat.contacts.observe(this, Observer { contacts ->
//            Log.d("HomeActivity", "✅ Contacts list: $contacts")
//
//            // TODO: update RecyclerView or TextView with contacts
//            adapter.updateData(contacts) // update RecyclerView
//        })




        // Fetch messages for selected user
//        val selectedUserId = "USER_ID_HERE"
//        ChatviewModel.fetchMessages(selectedUserId)
//
//        ChatviewModel.messages.observe(this) { messages ->
//            messages.forEach {
//                Log.d("ChatActivity", "Message: ${it.text} from ${it.senderId}")
//            }
//        }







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


//    image upload on server update my profile pic============================================================

    // Convert selected image → Base64 and send to ViewModel
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            val imageUri = data.data ?: return
            val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, imageUri)

            // Compress image to reduce size
            val baos = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, baos)  // 50% quality
            val bytes = baos.toByteArray()

            val base64Image = Base64.encodeToString(bytes, Base64.NO_WRAP)


//            viewModelChat.updateProfile(jwtToken,base64Image)
        }
    }


    fun AppCompatActivity.replaceFragment(
        fragment: Fragment,
        containerId: Int,
        addToBackStack: Boolean = true
    ) {
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(containerId, fragment)
        if (addToBackStack) {
            transaction.addToBackStack(fragment::class.java.simpleName)
        }
        transaction.commit()
    }





}