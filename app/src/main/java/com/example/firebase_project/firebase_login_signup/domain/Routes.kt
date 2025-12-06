package com.example.firebase_project.firebase_login_signup.domain

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    data object login: Routes()
    @Serializable
    data object signup: Routes()
    @Serializable
    data object home: Routes()
}