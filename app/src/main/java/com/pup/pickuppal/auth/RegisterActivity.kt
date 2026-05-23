package com.pup.pickuppal.auth

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import com.pup.pickuppal.R

class RegisterActivity : Activity(), IRegisterView {

    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvRegisterError: TextView
    private lateinit var tvLoginLink: TextView
    private lateinit var pbRegisterLoading: ProgressBar
    private lateinit var presenter: RegisterPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        etUsername        = findViewById(R.id.etRegUsername)
        etEmail           = findViewById(R.id.etRegEmail)
        etPassword        = findViewById(R.id.etRegPassword)
        etConfirmPassword = findViewById(R.id.etRegConfirmPassword)
        btnRegister       = findViewById(R.id.btnRegister)
        tvRegisterError   = findViewById(R.id.tvRegisterError)
        tvLoginLink       = findViewById(R.id.tvLoginLink)
        pbRegisterLoading = findViewById(R.id.pbRegisterLoading)
        presenter = RegisterPresenter(this, this)
        btnRegister.setOnClickListener {
            presenter.onRegisterClicked(
                etUsername.text.toString().trim(),
                etEmail.text.toString().trim(),
                etPassword.text.toString(),
                etConfirmPassword.text.toString()
            )
        }
        tvLoginLink.setOnClickListener { navigateToLogin() }
    }

    override fun showLoading() { pbRegisterLoading.visibility = View.VISIBLE; btnRegister.isEnabled = false }
    override fun hideLoading() { pbRegisterLoading.visibility = View.GONE; btnRegister.isEnabled = true }
    override fun showError(message: String) { tvRegisterError.text = message; tvRegisterError.visibility = View.VISIBLE }
    override fun navigateToLogin() { startActivity(Intent(this, LoginActivity::class.java)); finish() }
}
