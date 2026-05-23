package com.pup.pickuppal.notifications

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pup.pickuppal.R
import com.pup.pickuppal.model.Notification

class NotificationsActivity : Activity(), INotificationsView {

    private lateinit var rvNotifications: RecyclerView
    private lateinit var tvNotifsEmpty: TextView
    private lateinit var presenter: NotificationsPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)
        rvNotifications = findViewById(R.id.rvNotifications)
        tvNotifsEmpty   = findViewById(R.id.tvNotifsEmpty)
        rvNotifications.layoutManager = LinearLayoutManager(this)
        presenter = NotificationsPresenter(this, this)
        presenter.loadNotifications()
    }

    override fun showNotifications(notifications: List<Notification>) {
        rvNotifications.visibility = View.VISIBLE
        tvNotifsEmpty.visibility = View.GONE
        rvNotifications.adapter = NotificationsAdapter(notifications)
    }

    override fun showEmpty() {
        rvNotifications.visibility = View.GONE
        tvNotifsEmpty.visibility = View.VISIBLE
    }
}
