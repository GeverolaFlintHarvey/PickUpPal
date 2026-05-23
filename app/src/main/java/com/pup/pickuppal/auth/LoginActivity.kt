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
import com.pup.pickuppal.dashboard.DashboardActivity

class LoginActivity : Activity(), ILoginView {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvLoginError: TextView
    private lateinit var tvRegisterLink: TextView
    private lateinit var pbLoginLoading: ProgressBar
    private lateinit var presenter: LoginPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        etUsername     = findViewById(R.id.etUsername)
        etPassword     = findViewById(R.id.etPassword)
        btnLogin       = findViewById(R.id.btnLogin)
        tvLoginError   = findViewById(R.id.tvLoginError)
        tvRegisterLink = findViewById(R.id.tvRegisterLink)
        pbLoginLoading = findViewById(R.id.pbLoginLoading)
        presenter = LoginPresenter(this, this)
        btnLogin.setOnClickListener {
            presenter.onLoginClicked(etUsername.text.toString().trim(), etPassword.text.toString())
        }
        tvRegisterLink.setOnClickListener { presenter.onRegisterClicked() }
    }

    override fun showLoading() { pbLoginLoading.visibility = View.VISIBLE; btnLogin.isEnabled = false }
    override fun hideLoading() { pbLoginLoading.visibility = View.GONE; btnLogin.isEnabled = true }
    override fun showError(message: String) { tvLoginError.text = message; tvLoginError.visibility = View.VISIBLE }
    override fun navigateToDashboard() { startActivity(Intent(this, DashboardActivity::class.java)); finish() }
    override fun navigateToRegister() { startActivity(Intent(this, RegisterActivity::class.java)) }
}
