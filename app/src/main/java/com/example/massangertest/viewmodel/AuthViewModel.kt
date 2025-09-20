package com.example.massangertest.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.*
import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.UserResponse
import com.example.massangertest.data.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repo: AuthRepository, private val context: Context) : ViewModel() {

    private val _signupResult = MutableLiveData<Result<UserResponse>>()
    val signupResult: LiveData<Result<UserResponse>> = _signupResult


    fun signup(fullName: String, email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repo.signup(SignupRequest(fullName, email, password), context)
                if (response.isSuccessful) {
                    response.body()?.let {
                        _signupResult.value = Result.success(it)
                    }
                } else {
                    _signupResult.value = Result.failure(Exception("Signup failed: ${response.errorBody()?.string()}"))
                }
            } catch (e: Exception) {
                _signupResult.value = Result.failure(e)
            }
        }
    }
}
