package com.pup.pickuppal.data

import android.content.Context
import android.content.SharedPreferences
import com.pup.pickuppal.model.BorrowRequest
import com.pup.pickuppal.model.Item
import com.pup.pickuppal.model.Notification
import com.pup.pickuppal.model.User
import org.json.JSONArray
import org.json.JSONObject

object LocalStorage {

    private const val PREF_NAME = "pickuppal_prefs"
    private const val KEY_USERS = "users"
    private const val KEY_ITEMS = "items"
    private const val KEY_REQUESTS = "requests"
    private const val KEY_NOTIFICATIONS = "notifications"
    private const val KEY_LOGGED_IN_USER = "logged_in_user"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveLoggedInUser(context: Context, username: String) =
        prefs(context).edit().putString(KEY_LOGGED_IN_USER, username).apply()

    fun getLoggedInUser(context: Context): String =
        prefs(context).getString(KEY_LOGGED_IN_USER, "") ?: ""

    fun clearSession(context: Context) =
        prefs(context).edit().remove(KEY_LOGGED_IN_USER).apply()

    fun saveUser(context: Context, user: User) {
        val users = getUsers(context).toMutableList()
        users.removeAll { it.username == user.username }
        users.add(user)
        val arr = JSONArray()
        users.forEach {
            arr.put(JSONObject().apply {
                put("username", it.username)
                put("password", it.password)
                put("email", it.email)
                put("rating", it.rating)
            })
        }
        prefs(context).edit().putString(KEY_USERS, arr.toString()).apply()
    }

    fun getUsers(context: Context): List<User> {
        val json = prefs(context).getString(KEY_USERS, "[]") ?: "[]"
        val arr = JSONArray(json)
        return (0 until arr.length()).map {
            val o = arr.getJSONObject(it)
            User(o.getString("username"), o.getString("password"),
                o.getString("email"), o.getDouble("rating").toFloat())
        }
    }

    fun findUser(context: Context, username: String): User? =
        getUsers(context).find { it.username == username }

    fun saveItem(context: Context, item: Item) {
        val items = getItems(context).toMutableList()
        items.removeAll { it.id == item.id }
        items.add(item)
        val arr = JSONArray()
        items.forEach {
            arr.put(JSONObject().apply {
                put("id", it.id)
                put("title", it.title)
                put("description", it.description)
                put("condition", it.condition)
                put("ownerUsername", it.ownerUsername)
                put("isAvailable", it.isAvailable)
            })
        }
        prefs(context).edit().putString(KEY_ITEMS, arr.toString()).apply()
    }

    fun getItems(context: Context): List<Item> {
        val json = prefs(context).getString(KEY_ITEMS, "[]") ?: "[]"
        val arr = JSONArray(json)
        return (0 until arr.length()).map {
            val o = arr.getJSONObject(it)
            Item(o.getString("id"), o.getString("title"), o.getString("description"),
                o.getString("condition"), o.getString("ownerUsername"), o.getBoolean("isAvailable"))
        }
    }

    fun saveRequest(context: Context, request: BorrowRequest) {
        val requests = getRequests(context).toMutableList()
        requests.removeAll { it.id == request.id }
        requests.add(request)
        val arr = JSONArray()
        requests.forEach {
            arr.put(JSONObject().apply {
                put("id", it.id)
                put("itemId", it.itemId)
                put("itemTitle", it.itemTitle)
                put("requesterUsername", it.requesterUsername)
                put("ownerUsername", it.ownerUsername)
                put("status", it.status)
            })
        }
        prefs(context).edit().putString(KEY_REQUESTS, arr.toString()).apply()
    }

    fun getRequests(context: Context): List<BorrowRequest> {
        val json = prefs(context).getString(KEY_REQUESTS, "[]") ?: "[]"
        val arr = JSONArray(json)
        return (0 until arr.length()).map {
            val o = arr.getJSONObject(it)
            BorrowRequest(o.getString("id"), o.getString("itemId"), o.getString("itemTitle"),
                o.getString("requesterUsername"), o.getString("ownerUsername"), o.getString("status"))
        }
    }

    fun addNotification(context: Context, notification: Notification) {
        val list = getNotifications(context).toMutableList()
        list.add(0, notification)
        val arr = JSONArray()
        list.forEach {
            arr.put(JSONObject().apply {
                put("id", it.id)
                put("message", it.message)
                put("isRead", it.isRead)
            })
        }
        prefs(context).edit().putString(KEY_NOTIFICATIONS, arr.toString()).apply()
    }

    fun getNotifications(context: Context): List<Notification> {
        val json = prefs(context).getString(KEY_NOTIFICATIONS, "[]") ?: "[]"
        val arr = JSONArray(json)
        return (0 until arr.length()).map {
            val o = arr.getJSONObject(it)
            Notification(o.getString("id"), o.getString("message"), o.getBoolean("isRead"))
        }
    }
}
