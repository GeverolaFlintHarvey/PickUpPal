package com.pup.pickuppal.notifications

import android.content.Context
import com.pup.pickuppal.data.LocalStorage

class NotificationsPresenter(private val view: INotificationsView, private val context: Context) {

    fun loadNotifications() {
        val notifs = LocalStorage.getNotifications(context)
        if (notifs.isEmpty()) view.showEmpty() else view.showNotifications(notifs)
    }
}
