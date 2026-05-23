package com.pup.pickuppal.profile

import com.pup.pickuppal.model.BorrowRequest

interface IProfileView {
    fun showUsername(username: String)
    fun showHistory(requests: List<BorrowRequest>)
    fun showEmpty()
}
