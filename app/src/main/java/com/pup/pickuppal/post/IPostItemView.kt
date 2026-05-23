package com.pup.pickuppal.post

interface IPostItemView {
    fun showError(message: String)
    fun showSuccess()
    fun navigateBack()
}
