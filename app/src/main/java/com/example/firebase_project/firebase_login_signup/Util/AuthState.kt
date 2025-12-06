package com.example.firebase_project.firebase_login_signup.Util

//sealed class AuthState {
//    data object idle: AuthState()
//    data object Authentatied: AuthState()
//    data object Unauthentatied: AuthState()
//    data object Loading: AuthState()
//    data class Error(val message: String): AuthState()
//}

sealed class AuthState {
    data object idle: AuthState()
    data object Loading : AuthState()

    data object Authentatied: AuthState()      // Existing user login ho gaya
    data object NewUserSignup : AuthState()      // User pehli dafa signup hua

    data object Unauthentatied : AuthState()
    data class Error(val message: String) : AuthState()
}
