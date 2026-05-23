package com.pup.pickuppal.model

data class User(
    val username: String = "",
    val password: String = "",
    val email: String = "",
    val rating: Float = 5.0f
)
