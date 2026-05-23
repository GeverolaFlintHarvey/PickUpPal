package com.pup.pickuppal.notifications

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pup.pickuppal.R
import com.pup.pickuppal.model.Notification

class NotificationsAdapter(private val notifications: List<Notification>) :
    RecyclerView.Adapter<NotificationsAdapter.NotifViewHolder>() {

    inner class NotifViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNotifMessage: TextView = view.findViewById(R.id.tvNotifMessage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_notification, parent, false)
        return NotifViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotifViewHolder, position: Int) {
        holder.tvNotifMessage.text = notifications[position].message
    }

    override fun getItemCount() = notifications.size
}
