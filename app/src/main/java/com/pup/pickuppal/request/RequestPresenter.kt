package com.pup.pickuppal.request

import android.content.Context
import com.pup.pickuppal.data.LocalStorage
import com.pup.pickuppal.model.BorrowRequest
import com.pup.pickuppal.model.Notification
import java.util.UUID

class RequestPresenter(private val view: IRequestView, private val context: Context) {

    private var currentItemId: String = ""

    fun loadItem(itemId: String) {
        currentItemId = itemId
        val item = LocalStorage.getItems(context).find { it.id == itemId }
        if (item == null) { view.showError("Item not found"); return }
        view.showItemDetails(item)
    }

    fun onRequestClicked() {
        val item = LocalStorage.getItems(context).find { it.id == currentItemId }
        if (item == null) { view.showError("Item not found"); return }
        val requester = LocalStorage.getLoggedInUser(context)
        if (requester == item.ownerUsername) { view.showError("You cannot borrow your own item"); return }
        val request = BorrowRequest(UUID.randomUUID().toString(), item.id, item.title, requester, item.ownerUsername)
        LocalStorage.saveRequest(context, request)
        LocalStorage.addNotification(context, Notification(UUID.randomUUID().toString(),
            "$requester requested to borrow '${item.title}'"))
        view.showSuccess()
        view.navigateBack()
    }
}
