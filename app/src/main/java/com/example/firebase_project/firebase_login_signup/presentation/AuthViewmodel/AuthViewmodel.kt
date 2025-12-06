package com.example.firebase_project.firebase_login_signup.presentation.AuthViewmodel

import android.content.Context
import android.media.metrics.Event
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebase_project.R
import com.example.firebase_project.firebase_login_signup.Util.AuthState
import com.example.firebase_project.firebase_login_signup.Util.AuthState.*
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import org.json.JSONObject
import java.util.Base64

class AuthViewmodel(): ViewModel() {
    val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val _authstate = MutableStateFlow<AuthState>(AuthState.idle)
    val authstate: StateFlow<AuthState> = _authstate




    init {
//        checkAuthstatus()
    }

    // check authstatus
    fun checkAuthstatus() {
        if (auth.currentUser == null) {
            _authstate.value = Unauthentatied
        } else {
            _authstate.value = Authentatied
        }
    }

    //login
    fun login(emil: String, password: String) {
        if (emil.isEmpty() || password.isEmpty()) {
            _authstate.value = Error("Fields are Empty!")
            return
        } else {
            auth.signInWithEmailAndPassword(emil, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        _authstate.value = Authentatied
                    } else {
                        _authstate.value = Error(task.exception?.message ?: "Something wet wrong")
                    }
                }
        }
    }

    //Signup
    fun signup(emil: String, password: String) {
        if (emil.isEmpty() || password.isEmpty()) {
            _authstate.value = Error("Fields are Empty!")
            return
        } else {
            auth.createUserWithEmailAndPassword(emil, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        _authstate.value = Authentatied
                    } else {
                        _authstate.value = Error(task.exception?.message ?: "Something wet wrong")
                    }
                }
        }
    }

    //Sinout
    fun sigout() {
        auth.signOut()
        _authstate.value = AuthState.Unauthentatied
    }

    fun resetState() {
        _authstate.value = AuthState.idle
    }


//  suspend fun signInwithGoogle(context: Context) {
//      val credentialManager = CredentialManager.create(context)
//
//      val token = context.getString(R.string.web_client_id)
//
//      val googleIdOption = GetGoogleIdOption.Builder()
//          .setServerClientId(token)
//          .setFilterByAuthorizedAccounts(false)
//          .build()
//
//      val request = GetCredentialRequest.Builder()
//          .addCredentialOption(googleIdOption)
//          .build()
//      try {
//          val result = credentialManager.getCredential(context, request)
//          val googleIdTokenCredential = result.credential as GoogleIdTokenCredential
//          val idToken = googleIdTokenCredential.idToken
//
//
//          // User not exist → continue sign up
//          val credential = GoogleAuthProvider.getCredential(idToken, null)
//          Firebase.auth.signInWithCredential(credential).await()
//
//          _authstate.value = AuthState.Authentatied
//
//      } catch (e: GetCredentialException) {
//          Log.e("Auth", "SignInwith Google:$e")
//      }
//  }



//
suspend fun signInwithGoogle(context: Context, isSignupFlow: Boolean) {

    val credentialManager = CredentialManager.create(context)
    val token = context.getString(R.string.web_client_id)

    val googleIdOption = GetGoogleIdOption.Builder()
        .setServerClientId(token)
        .setFilterByAuthorizedAccounts(false)
        .build()

    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()

    try {
        val result = credentialManager.getCredential(context, request)
        val googleIdTokenCredential = result.credential as GoogleIdTokenCredential
        val idToken = googleIdTokenCredential.idToken

        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val authResult = Firebase.auth.signInWithCredential(credential).await()

        val isNewUser = authResult.additionalUserInfo?.isNewUser ?: false

        if (isSignupFlow) {
            //   SIGNUP FLOW
            if (!isNewUser) {
                // Existing account → Do NOT allow signup
                Firebase.auth.signOut()
                _authstate.value = AuthState.Error("This Gmail already registered. Please login instead.")
                return
            }

            // New user → signup success
            _authstate.value = AuthState.Authentatied

        } else {
            //   LOGIN FLOW
            // Both new and existing user can login
            _authstate.value = AuthState.Authentatied
        }

    } catch (e: Exception) {
        Log.e("Auth", "SignInwith Google: $e")
    }
}

}







