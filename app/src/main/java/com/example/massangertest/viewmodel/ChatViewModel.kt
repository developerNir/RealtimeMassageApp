package com.example.massangertest.viewmodel
import androidx.lifecycle.*
import com.example.massangertest.data.model.contract.AllContractUser
import com.example.massangertest.data.repository.ChatRepository
import kotlinx.coroutines.launch

class ChatViewModel (private val repository: ChatRepository) : ViewModel(){





        private val _contacts = MutableLiveData<List<AllContractUser>>()
        val contacts: LiveData<List<AllContractUser>> = _contacts

//        private val _messages = MutableLiveData<List<Message>>()
//        val messages: LiveData<List<Message>> = _messages

        fun loadContacts() {
            viewModelScope.launch {
                val result = repository.getAllContacts()
                _contacts.postValue(result ?: emptyList())
            }
        }

//        fun loadMessages(userId: String) {
//            viewModelScope.launch {
//                val result = repository.getMessagesByUserId(userId)
//                _messages.postValue(result ?: emptyList())
//            }
//        }
//    }



}