package com.pup.pickuppal.post

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.view.View
import com.pup.pickuppal.R

class PostItemActivity : Activity(), IPostItemView {

    private lateinit var etTitle: EditText
    private lateinit var etDescription: EditText
    private lateinit var etCondition: EditText
    private lateinit var btnPost: Button
    private lateinit var tvPostError: TextView
    private lateinit var presenter: PostItemPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_item)
        etTitle       = findViewById(R.id.etItemTitle)
        etDescription = findViewById(R.id.etItemDescription)
        etCondition   = findViewById(R.id.etItemCondition)
        btnPost       = findViewById(R.id.btnPostItem)
        tvPostError   = findViewById(R.id.tvPostError)
        presenter = PostItemPresenter(this, this)
        btnPost.setOnClickListener {
            presenter.onPostClicked(
                etTitle.text.toString().trim(),
                etDescription.text.toString().trim(),
                etCondition.text.toString().trim()
            )
        }
    }

    override fun showError(message: String) { tvPostError.text = message; tvPostError.visibility = View.VISIBLE }
    override fun showSuccess() { Toast.makeText(this, "Item posted!", Toast.LENGTH_SHORT).show() }
    override fun navigateBack() { finish() }
}
