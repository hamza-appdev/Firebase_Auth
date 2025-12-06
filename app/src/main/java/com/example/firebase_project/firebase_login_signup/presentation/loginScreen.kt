package com.example.firebase_project.firebase_login_signup.presentation

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import androidx.navigation.NavHostController
import com.example.firebase_project.R
import com.example.firebase_project.R.string.web_client_id
import com.example.firebase_project.firebase_login_signup.Util.AuthState
import com.example.firebase_project.firebase_login_signup.domain.Routes
import com.example.firebase_project.firebase_login_signup.presentation.AuthViewmodel.AuthViewmodel
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.SignInButton
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch
import java.nio.file.WatchEvent

@Composable
fun loginScreen (navHostController: NavHostController,authViewmodel: AuthViewmodel) {
    Scaffold(){innerpadding->
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }

        val authState = authViewmodel.authstate.collectAsState()
        val context = LocalContext.current

        val scope = rememberCoroutineScope()


        LaunchedEffect(authState.value) {
            when(authState.value){
               is  AuthState.Authentatied -> navHostController.navigate(Routes.home) {
                   popUpTo(0)
                   { inclusive = true }// Removes entire back stack
//                   launchSingleTop = true
               }
                is AuthState.NewUserSignup -> {
                    navHostController.navigate(Routes.signup) {
                        popUpTo(0) { inclusive = true }
//                        launchSingleTop = true
                    }
                }
                is AuthState.Error -> {
                    Toast.makeText(context, ((authState.value) as AuthState.Error).message, Toast.LENGTH_SHORT).show()
                    authViewmodel.resetState()
                }
                else -> Unit
            }
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(innerpadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Login Page", style = TextStyle(
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            ))
            Spacer(modifier = Modifier.height(40.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {newemail->
                    email=newemail

                },
                label = {
                    Text("Enter Email")
                }
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password=it
                },
                visualTransformation = PasswordVisualTransformation(),
                label = {
                    Text("Enter Password")
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                modifier = Modifier.width(290.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue
                ),
                onClick = {
                    authViewmodel.login(email,password)

                }
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(10.dp))
            TextButton(onClick = {
                navHostController.navigate(Routes.signup)
            }) {
                Text("Don't have an account! Signup ")
            }
            //signin with google
            ElevatedButton(
                onClick = {
                  scope.launch {
//                   authViewmodel.signInwithGoogle(context)
                     authViewmodel.signInwithGoogle(context, isSignupFlow = false)

                  }
                },
                modifier = Modifier.width(290.dp).height(50.dp),
                enabled = authState != AuthState.Loading

            ) {


                Image(painter = painterResource(R.drawable.google_img), contentDescription = "google",
                    modifier = Modifier.size(50.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(5.dp))

                Text(text = "Login gmail")

            }

        }

    }
}
