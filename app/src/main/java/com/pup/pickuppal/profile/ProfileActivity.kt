package com.pup.pickuppal.profile

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pup.pickuppal.R
import com.pup.pickuppal.model.BorrowRequest

class ProfileActivity : Activity(), IProfileView {

    private lateinit var tvProfileUsername: TextView
    private lateinit var rvHistory: RecyclerView
    private lateinit var tvHistoryEmpty: TextView
    private lateinit var presenter: ProfilePresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        tvProfileUsername = findViewById(R.id.tvProfileUsername)
        rvHistory         = findViewById(R.id.rvHistory)
        tvHistoryEmpty    = findViewById(R.id.tvHistoryEmpty)
        rvHistory.layoutManager = LinearLayoutManager(this)
        presenter = ProfilePresenter(this, this)
        presenter.loadProfile()
    }

    override fun showUsername(username: String) { tvProfileUsername.text = username }
    override fun showHistory(requests: List<BorrowRequest>) {
        rvHistory.visibility = View.VISIBLE
        tvHistoryEmpty.visibility = View.GONE
        rvHistory.adapter = HistoryAdapter(requests)
    }
    override fun showEmpty() {
        rvHistory.visibility = View.GONE
        tvHistoryEmpty.visibility = View.VISIBLE
    }
}
