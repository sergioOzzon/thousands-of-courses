package com.sergioozzon.thousandsofcourses.ui.auth

import android.util.Patterns
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

class AuthViewModel : ViewModel() {

    private val _isEmailValidState = MutableStateFlow(false)
    private val isEmailValidState = _isEmailValidState.asStateFlow()

    private val _isPasswordValidState = MutableStateFlow(false)
    private val isPasswordValidState = _isPasswordValidState.asStateFlow()

    val isCredsValid = isEmailValidState
        .combine(isPasswordValidState) { isEmailValid, isPasswordValid ->
            isEmailValid && isPasswordValid
        }

    fun checkEmail(email: String) {
        _isEmailValidState.value =
            email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun checkPassword(password: String) {
        _isPasswordValidState.value = password.isNotBlank()
    }

}
