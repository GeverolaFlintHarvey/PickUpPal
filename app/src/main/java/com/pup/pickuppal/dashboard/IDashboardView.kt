package com.pup.pickuppal.dashboard

import com.pup.pickuppal.model.Item

interface IDashboardView {
    fun showItems(items: List<Item>)
    fun showEmpty()
    fun navigateToPostItem()
    fun navigateToProfile()
    fun navigateToNotifications()
    fun navigateToRequest(itemId: String)
    fun logout()
}
