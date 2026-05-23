package com.pup.pickuppal.request

import com.pup.pickuppal.model.Item

interface IRequestView {
    fun showItemDetails(item: Item)
    fun showError(message: String)
    fun showSuccess()
    fun navigateBack()
}
