package com.example.firebase_project.firebase_login_signup.domain

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firebase_project.firebase_login_signup.presentation.AuthViewmodel.AuthViewmodel
import com.example.firebase_project.firebase_login_signup.presentation.HomeScreen
import com.example.firebase_project.firebase_login_signup.presentation.SignupScreen
import com.example.firebase_project.firebase_login_signup.presentation.loginScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun NavScreen(authViewmodel: AuthViewmodel) {
    val navHostController = rememberNavController()
    val isLoggedIn = FirebaseAuth.getInstance().currentUser != null
    NavHost(navController = navHostController, startDestination = if (isLoggedIn) Routes.home else Routes.login) {

        composable<Routes.login> {
            loginScreen(navHostController,authViewmodel)
        }
        composable<Routes.signup> {
            SignupScreen(navHostController,authViewmodel)
        }
        composable<Routes.home> {
            HomeScreen(navHostController,authViewmodel)
        }
    }
}