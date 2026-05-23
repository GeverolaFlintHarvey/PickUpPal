package com.pup.pickuppal.auth

interface IRegisterView {
    fun showLoading()
    fun hideLoading()
    fun showError(message: String)
    fun navigateToLogin()
}
