package com.example.massangertest.viewmodel

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.*
import com.example.massangertest.data.model.user.LoginRequest
import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.UpdateProfileRequest
import com.example.massangertest.data.model.user.User
import com.example.massangertest.data.model.user.UserResponse
import com.example.massangertest.data.repository.AuthRepository
import com.example.massangertest.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AuthViewModel( private val repo: AuthRepository, private val context: Context) : ViewModel() {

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



    private val _loginResult = MutableLiveData<UserResponse?>()
    val loginResult: LiveData<UserResponse?> = _loginResult

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val response = repo.login(LoginRequest(email, password), context)
            if (response.isSuccessful) {
                _loginResult.postValue(response.body())
            } else {
                _loginResult.postValue(null)
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            val response = repo.logout(context)
            if (response.isSuccessful) {
                // clear saved session
                context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                    .edit()
                    .clear()
                    .apply()
            }
        }
    }



//    private val _updateProfileResult = MutableStateFlow<Response<UserResponse>?>(null)
//    val updateProfileResult: StateFlow<Response<UserResponse>?> = _updateProfileResult
//
//    fun updateProfile(jwtToken: String, base64Image: String) {
//        viewModelScope.launch {
//            val response = repo.updateProfile(jwtToken, UpdateProfileRequest(base64Image), context)
//            _updateProfileResult.value = response
//        }
//
//    }





//    Contract =================list get ==================================================================



}
