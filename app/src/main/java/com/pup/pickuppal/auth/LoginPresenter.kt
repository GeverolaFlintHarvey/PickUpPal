package com.pup.pickuppal.auth

import android.content.Context
import com.pup.pickuppal.data.LocalStorage

class LoginPresenter(private val view: ILoginView, private val context: Context) {

    fun onLoginClicked(username: String, password: String) {
        if (username.isEmpty() || password.isEmpty()) {
            view.showError("Please fill in all fields")
            return
        }
        view.showLoading()
        val user = LocalStorage.findUser(context, username)
        if (user == null || user.password != password) {
            view.hideLoading()
            view.showError("Invalid username or password")
            return
        }
        LocalStorage.saveLoggedInUser(context, username)
        view.hideLoading()
        view.navigateToDashboard()
    }

    fun onRegisterClicked() = view.navigateToRegister()
}
