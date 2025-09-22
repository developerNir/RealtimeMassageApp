package com.example.massangertest.viewmodel
import androidx.lifecycle.*
import com.example.massangertest.data.repository.ChatRepository
//
//class ChatViewModel (private val repository: ChatRepository) : ViewModel(){
//
//
//
//
//
//        private val _contacts = MutableLiveData<List<AllContractUser>>()
//        val contacts: LiveData<List<AllContractUser>> = _contacts
//
////        private val _messages = MutableLiveData<List<Message>>()
////        val messages: LiveData<List<Message>> = _messages
//
//        fun loadContacts() {
//            viewModelScope.launch {
//                val result = repository.getAllContacts()
//                _contacts.postValue(result ?: emptyList())
//            }
//        }
//
////        fun loadMessages(userId: String) {
////            viewModelScope.launch {
////                val result = repository.getMessagesByUserId(userId)
////                _messages.postValue(result ?: emptyList())
////            }
////        }
////    }
//
//
//
//}


import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.massangertest.data.model.user.MessageResponse
import com.example.massangertest.data.model.user.User
import com.example.massangertest.data.model.user.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ChatViewModel(private val repository: ChatRepository) : ViewModel() {


//    private val _contacts = MutableLiveData<List<User>>()
//    val contacts: LiveData<List<User>> get() = _contacts
//
//    fun fetchContacts(jwtToken: String) {
//        repository.getAllContacts(jwtToken).enqueue(object : Callback<List<User>> {
//            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
//                if (response.isSuccessful) {
//                    _contacts.value = response.body()
//                    Log.d("ContactsVM", "✅ Contacts: ${response.body()}")
//                } else {
//                    Log.e("ContactsVM", "❌ Error body: ${response.errorBody()?.string()}")
//                }
//            }
//
//            override fun onFailure(call: Call<List<User>>, t: Throwable) {
//                Log.e("ContactsVM", "❌ Failed: ${t.message}")
//            }
//        })
//    }



    // Contacts list
    private val _contacts = MutableLiveData<List<User>>()
    val contacts: LiveData<List<User>> get() = _contacts

    // Loading state
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    // Error message
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> get() = _error

    fun fetchContacts(jwtToken: String) {
        _isLoading.value = true
        _error.value = null

        repository.getAllContacts(jwtToken).enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _contacts.value = response.body() ?: emptyList()
                    Log.d("ContactsVM", "✅ Contacts: ${response.body()}")
                } else {
                    _error.value = response.errorBody()?.string()
                    Log.e("ContactsVM", "❌ Error body: ${response.errorBody()?.string()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                _isLoading.value = false
                _error.value = t.message
                Log.e("ContactsVM", "❌ Failed: ${t.message}")
            }
        })
    }



    // all chat list ================================== user get ====================================

    // Contacts list
    private val _chatList = MutableLiveData<List<User>>()
    val chatList: LiveData<List<User>> get() = _chatList


    fun fetchAllChatList(jwtToken: String) {
        _isLoading.value = true
        _error.value = null

        repository.getAllChat(jwtToken).enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _chatList.value = response.body() ?: emptyList()
                    Log.d("ContactsVM", "✅ Chat: ${response.body()}")
                } else {
                    _error.value = response.errorBody()?.string()
                    Log.e("ContactsVM", "❌ Error body: ${response.errorBody()?.string()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                _isLoading.value = false
                _error.value = t.message
                Log.e("ContactsVM", "❌ Failed: ${t.message}")
            }
        })
    }







//
//    private val _user = MutableLiveData<MessageResponse>()
//    val user: LiveData<MessageResponse> = _user

    fun updateProfile(jwtToken: String, profilePicBase64: String) {
        repository.updateProfile(jwtToken, profilePicBase64)
            .enqueue(object : Callback<MessageResponse> {
                override fun onResponse(
                    call: Call<MessageResponse>,
                    response: Response<MessageResponse>
                ) {
                    if (response.isSuccessful) {
//                        _user.value = response.body()
                        Log.e("UpdateProfile", "Success: ${response}")
                    } else {
                        Log.e("UpdateProfile", "Error: ${response.errorBody()?.string()}")
                    }
                }

                override fun onFailure(call: Call<MessageResponse>, t: Throwable) {
                    Log.e("UpdateProfile", "Failure: ${t.message}")
                }
            })
    }

//    fun fetchMessages(userId: String) {
//        repository.getMessagesByUserId(userId).enqueue(object : Callback<List<Message>> {
//            override fun onResponse(call: Call<List<Message>>, response: Response<List<Message>>) {
//                if (response.isSuccessful) {
//                    _messages.value = response.body()
//                }
//            }
//            override fun onFailure(call: Call<List<Message>>, t: Throwable) {}
//        })
//    }
}




