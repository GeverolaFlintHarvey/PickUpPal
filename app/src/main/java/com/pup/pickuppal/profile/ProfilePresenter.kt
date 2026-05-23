package com.pup.pickuppal.profile

import android.content.Context
import com.pup.pickuppal.data.LocalStorage

class ProfilePresenter(private val view: IProfileView, private val context: Context) {

    fun loadProfile() {
        val username = LocalStorage.getLoggedInUser(context)
        view.showUsername(username)
        val history = LocalStorage.getRequests(context).filter {
            it.requesterUsername == username || it.ownerUsername == username
        }
        if (history.isEmpty()) view.showEmpty() else view.showHistory(history)
    }
}
