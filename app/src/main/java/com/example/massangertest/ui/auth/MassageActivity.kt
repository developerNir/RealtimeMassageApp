package com.example.massangertest.ui.auth

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.massangertest.R
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.massage.MessageRequest
import com.example.massangertest.utils.cookies.CookieManager
import com.example.massangertest.utils.helper.SessionManager
import com.example.massangertest.utils.helper.SocketHandler
import io.socket.client.IO
import io.socket.client.Socket
import kotlinx.coroutines.launch

import org.json.JSONObject

class MassageActivity : AppCompatActivity() {

    private lateinit var socket: Socket

    private lateinit var edtMessage: EditText
    private lateinit var btnSend: ImageButton

    private var receiverId = "" // pass from intent
    private var jwtToken = "" // get from login


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_massage)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val cookisManager = CookieManager
        jwtToken = cookisManager.getCookies(this).toString()


        edtMessage = findViewById<EditText>(R.id.edtMessage)
        btnSend = findViewById<ImageButton>(R.id.btnSend)


        // --- Setup Socket.IO ---

        initSocket()



        SocketHandler.setSocket(jwtToken)
        val socket = SocketHandler.getSocket()
        SocketHandler.establishConnection()

        socket?.on(Socket.EVENT_CONNECT) {
            Log.d("SOCKET", "Connected to server")
        }

        socket?.on("newMessage") { args ->
            if (args.isNotEmpty()) {
                val data = args[0] as JSONObject
                val senderId = data.optString("senderId")
                val text = data.optString("text")
                runOnUiThread {
                    Log.d("NEW_MESSAGE", "From $senderId: $text")
                    // TODO: update RecyclerView
                }
            }
        }





        // --- Send message via REST ---
        btnSend.setOnClickListener {
            val messageText = edtMessage.text.toString()
            if (messageText.isNotBlank()) {
                lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.getApi(this@MassageActivity).sendMessage(
                            receiverId,
                            MessageRequest(text = messageText)
                        )
                        Log.d("SEND_MESSAGE", "Sent: ${response}")
                        edtMessage.text.clear()
                    } catch (e: Exception) {
                        Log.e("API_ERROR", "Error sending: ${e.message}")
                    }
                }
            }
        }






//        // --- REST API call ---
//        lifecycleScope.launch {
//            try {
//                val notifications = RetrofitClient.api.getNotifications()
//                notifications.forEach {
//                    Log.d("API_RESPONSE", "Title: ${it.title}, Message: ${it.description}")
//                }
//            } catch (e: Exception) {
//                Log.e("API_ERROR", "Error: ${e.message}")
//            }
//        }
//
//        // --- WebSocket Setup ---
//        SocketHandler.initSocket()
//        SocketManager.connect()
//
//        SocketManager.socket.on(Socket.EVENT_CONNECT) {
//            Log.d("SOCKET", "Connected to server")
//        }
//
//        SocketManager.socket.on("new_notification") { args ->
//            if (args.isNotEmpty()) {
//                val data = args[0] as JSONObject
//                val title = data.optString("title")
//                val message = data.optString("description")
//                runOnUiThread {
//                    Log.d("SOCKET_MESSAGE", "New notification: $title - $message")
//                }
//            }
//        }
//
//        SocketManager.socket.on(Socket.EVENT_DISCONNECT) {
//            Log.d("SOCKET", "Disconnected from server")
//        }
//
//








//        SocketHandler.setSocket()
//        socket = SocketHandler.getSocket()
//        SocketHandler.establishConnection()
//
//        // Listen for events
//        socket.on("message") { args ->
//            if (args[0] != null) {
//                val data = args[0] as JSONObject
//                runOnUiThread {
//                    println("📩 New message: $data")
//                }
//            }
//        }
//
//        // Emit event
//        socket.emit("message", JSONObject().put("msg", "Hello from Android"))




        val userImage = findViewById<ImageView>(R.id.imgUser)
        val userNameTextView = findViewById<TextView>(R.id.txtUserName)
        val backButton = findViewById<ImageButton>(R.id.backBtn)


        // Get data from Intent
        val userId = intent.getStringExtra("userId")
        val userName = intent.getStringExtra("userName")
        val userProfilePic = intent.getStringExtra("userImage")


        receiverId = userId.toString()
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


override fun onDestroy() {
    super.onDestroy()
    SocketHandler.closeConnection()
}







    private fun initSocket() {
        try {
            val opts = IO.Options()
            // Example: if you need JWT or Cookie
            // opts.extraHeaders = mapOf("cookie" to listOf("jwt=your_token_here"))

            socket = IO.socket("https://massagertestrealtimedata-u8337.sevalla.app", opts)

            socket?.on(Socket.EVENT_CONNECT) {
                runOnUiThread {
                    Log.d("SOCKET", "✅ Connected to server")
                }
            }

            socket?.on("newMessage") { args ->
                val messageJson = args[0] as JSONObject
                runOnUiThread {
                    Log.d("SOCKET", "📩 New Message: $messageJson")
                }
            }

            socket?.on(Socket.EVENT_DISCONNECT) {
                runOnUiThread {
                    Log.d("SOCKET", "❌ Disconnected")
                }
            }

            socket?.connect()

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }












}