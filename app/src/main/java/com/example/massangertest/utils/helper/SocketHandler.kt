package com.example.massangertest.utils.helper

import android.util.Log
import io.socket.client.IO
import io.socket.client.Socket




object SocketHandler {
    private var mSocket: Socket? = null
    private const val BASE_URL ="https://massagertestrealtimedata-u8337.sevalla.app/api/" // your backend URL

    fun setSocket(token: String) {
        val opts = IO.Options().apply {
            reconnection = true
            Log.d("SEND_MESSAGE", "setSocket: ${token}")
            extraHeaders = mapOf("cookie" to listOf("$token"))
        }
        mSocket = IO.socket(BASE_URL, opts)
    }

    fun getSocket(): Socket? = mSocket

    fun establishConnection() {
        mSocket?.connect()
    }

    fun closeConnection() {
        mSocket?.disconnect()
    }
}
