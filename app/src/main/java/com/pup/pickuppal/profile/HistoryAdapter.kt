package com.pup.pickuppal.profile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pup.pickuppal.R
import com.pup.pickuppal.model.BorrowRequest

class HistoryAdapter(private val requests: List<BorrowRequest>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    inner class HistoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvHistoryItem: TextView = view.findViewById(R.id.tvHistoryItem)
        val tvHistoryStatus: TextView = view.findViewById(R.id.tvHistoryStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.tvHistoryItem.text = requests[position].itemTitle
        holder.tvHistoryStatus.text = "Status: ${requests[position].status}"
    }

    override fun getItemCount() = requests.size
}
