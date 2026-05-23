package com.pup.pickuppal.model

data class BorrowRequest(
    val id: String = "",
    val itemId: String = "",
    val itemTitle: String = "",
    val requesterUsername: String = "",
    val ownerUsername: String = "",
    val status: String = "pending"
)
