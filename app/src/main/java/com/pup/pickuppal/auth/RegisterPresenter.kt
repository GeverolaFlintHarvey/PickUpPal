package com.pup.pickuppal.auth

import android.content.Context
import com.pup.pickuppal.data.LocalStorage
import com.pup.pickuppal.model.User

class RegisterPresenter(private val view: IRegisterView, private val context: Context) {

    fun onRegisterClicked(username: String, email: String, password: String, confirmPassword: String) {
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            view.showError("Please fill in all fields"); return
        }
        if (password != confirmPassword) {
            view.showError("Passwords do not match"); return
        }
        if (password.length < 6) {
            view.showError("Password must be at least 6 characters"); return
        }
        if (LocalStorage.findUser(context, username) != null) {
            view.showError("Username already taken"); return
        }
        view.showLoading()
        LocalStorage.saveUser(context, User(username, password, email))
        view.hideLoading()
        view.navigateToLogin()
    }
}
