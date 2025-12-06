package com.example.firebase_project.firebase_login_signup.presentation

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firebase_project.firebase_login_signup.Util.AuthState
import com.example.firebase_project.firebase_login_signup.domain.Routes
import com.example.firebase_project.firebase_login_signup.presentation.AuthViewmodel.AuthViewmodel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(navHostController: NavHostController,authViewmodel: AuthViewmodel) {

    val authState = authViewmodel.authstate.collectAsState()
    val context = LocalContext.current

    val credentialManager = CredentialManager.create(context)
    val scope = rememberCoroutineScope ()

    LaunchedEffect(authState.value) {
        when(authState.value){
            is  AuthState.Unauthentatied -> navHostController.navigate(Routes.login)
            else -> Unit
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Home Page", style = TextStyle(
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(40.dp))
        Text("Wellcome: ${authViewmodel.auth.currentUser?.email}!",
            style = TextStyle(
            fontSize = 18.sp,
        ))
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            modifier = Modifier.width(190.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue
            ),
            onClick = {
                scope.launch {
                    try {
                        credentialManager.clearCredentialState(ClearCredentialStateRequest())
                        authViewmodel.sigout()
                    }catch (e: ClassCastException){
                        Log.e("TAG","HomeScreen:Couldnot clear credientials:${e.localizedMessage}")

                    }

                }


            }
        ) {
            Text("Logout")
        }

    }
}