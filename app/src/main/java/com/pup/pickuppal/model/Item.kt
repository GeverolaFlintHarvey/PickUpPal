package com.pup.pickuppal.model

data class Item(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val condition: String = "",
    val ownerUsername: String = "",
    val isAvailable: Boolean = true
)
