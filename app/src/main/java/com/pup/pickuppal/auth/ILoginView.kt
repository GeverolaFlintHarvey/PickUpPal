package com.pup.pickuppal.auth

interface ILoginView {
    fun showLoading()
    fun hideLoading()
    fun showError(message: String)
    fun navigateToDashboard()
    fun navigateToRegister()
}
