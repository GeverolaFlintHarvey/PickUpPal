package com.pup.pickuppal.notifications

import com.pup.pickuppal.model.Notification

interface INotificationsView {
    fun showNotifications(notifications: List<Notification>)
    fun showEmpty()
}
