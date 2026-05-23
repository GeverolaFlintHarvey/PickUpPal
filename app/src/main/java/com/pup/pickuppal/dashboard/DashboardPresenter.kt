package com.pup.pickuppal.dashboard

import android.content.Context
import com.pup.pickuppal.data.LocalStorage

class DashboardPresenter(private val view: IDashboardView, private val context: Context) {

    fun loadItems() {
        val items = LocalStorage.getItems(context).filter { it.isAvailable }
        if (items.isEmpty()) view.showEmpty() else view.showItems(items)
    }

    fun onPostItemClicked() = view.navigateToPostItem()
    fun onProfileClicked() = view.navigateToProfile()
    fun onNotificationsClicked() = view.navigateToNotifications()
    fun onItemClicked(itemId: String) = view.navigateToRequest(itemId)

    fun onLogoutClicked() {
        LocalStorage.clearSession(context)
        view.logout()
    }
}
