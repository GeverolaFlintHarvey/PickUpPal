package com.pup.pickuppal.post

import android.content.Context
import com.pup.pickuppal.data.LocalStorage
import com.pup.pickuppal.model.Item
import java.util.UUID

class PostItemPresenter(private val view: IPostItemView, private val context: Context) {

    fun onPostClicked(title: String, description: String, condition: String) {
        if (title.isEmpty() || description.isEmpty() || condition.isEmpty()) {
            view.showError("Please fill in all fields"); return
        }
        val owner = LocalStorage.getLoggedInUser(context)
        val item = Item(UUID.randomUUID().toString(), title, description, condition, owner, true)
        LocalStorage.saveItem(context, item)
        view.showSuccess()
        view.navigateBack()
    }
}
