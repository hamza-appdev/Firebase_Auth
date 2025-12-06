package com.example.firebase_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.firebase_project.firebase_login_signup.domain.NavScreen
import com.example.firebase_project.firebase_login_signup.presentation.AuthViewmodel.AuthViewmodel
import com.example.firebase_project.ui.theme.Firebase_ProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
          val authViewmodel= ViewModelProvider(this)[AuthViewmodel::class.java]
            Firebase_ProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavScreen(authViewmodel = authViewmodel)
                }
            }
        }
    }
}

