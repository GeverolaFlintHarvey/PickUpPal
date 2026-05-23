package com.pup.pickuppal.request

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.pup.pickuppal.R
import com.pup.pickuppal.model.Item

class RequestActivity : Activity(), IRequestView {

    private lateinit var tvRequestItemTitle: TextView
    private lateinit var tvRequestItemDesc: TextView
    private lateinit var tvRequestItemCondition: TextView
    private lateinit var tvRequestItemOwner: TextView
    private lateinit var btnSendRequest: Button
    private lateinit var tvRequestError: TextView
    private lateinit var presenter: RequestPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_request)
        tvRequestItemTitle     = findViewById(R.id.tvRequestItemTitle)
        tvRequestItemDesc      = findViewById(R.id.tvRequestItemDesc)
        tvRequestItemCondition = findViewById(R.id.tvRequestItemCondition)
        tvRequestItemOwner     = findViewById(R.id.tvRequestItemOwner)
        btnSendRequest         = findViewById(R.id.btnSendRequest)
        tvRequestError         = findViewById(R.id.tvRequestError)
        presenter = RequestPresenter(this, this)
        val itemId = intent.getStringExtra("item_id") ?: ""
        presenter.loadItem(itemId)
        btnSendRequest.setOnClickListener { presenter.onRequestClicked() }
    }

    override fun showItemDetails(item: Item) {
        tvRequestItemTitle.text = item.title
        tvRequestItemDesc.text = item.description
        tvRequestItemCondition.text = "Condition: ${item.condition}"
        tvRequestItemOwner.text = "Owner: ${item.ownerUsername}"
    }

    override fun showError(message: String) { tvRequestError.text = message; tvRequestError.visibility = View.VISIBLE }
    override fun showSuccess() { Toast.makeText(this, "Request sent!", Toast.LENGTH_SHORT).show() }
    override fun navigateBack() { finish() }
}
