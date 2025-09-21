package com.example.massangertest.viewmodel
import androidx.lifecycle.*
import com.example.massangertest.data.model.contract.AllContractUser
import com.example.massangertest.data.repository.ChatRepository
import kotlinx.coroutines.launch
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



import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.massangertest.data.model.user.User
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ChatViewModel(private val repository: ChatRepository) : ViewModel() {


    private val _contacts = MutableLiveData<List<User>>()
    val contacts: LiveData<List<User>> get() = _contacts

    fun fetchContacts(jwtToken: String) {
        repository.getAllContacts(jwtToken).enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful) {
                    _contacts.value = response.body()
                    Log.d("ContactsVM", "✅ Contacts: ${response.body()}")
                } else {
                    Log.e("ContactsVM", "❌ Error body: ${response.errorBody()?.string()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Log.e("ContactsVM", "❌ Failed: ${t.message}")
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
