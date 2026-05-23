package com.pup.pickuppal.dashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.preference.PreferenceManager
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pup.pickuppal.R
import com.pup.pickuppal.auth.LoginActivity
import com.pup.pickuppal.model.Item
import com.pup.pickuppal.notifications.NotificationsActivity
import com.pup.pickuppal.post.PostItemActivity
import com.pup.pickuppal.profile.ProfileActivity
import com.pup.pickuppal.request.RequestActivity
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class DashboardActivity : Activity(), IDashboardView {

    private lateinit var mapView: MapView
    private lateinit var rvItems: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var btnPostItem: Button
    private lateinit var btnTabLend: Button
    private lateinit var btnTabRequest: Button
    private lateinit var navDashboard: LinearLayout
    private lateinit var navNotifications: LinearLayout
    private lateinit var navProfile: LinearLayout
    private lateinit var etSearch: EditText
    private lateinit var adapter: ItemAdapter
    private lateinit var presenter: DashboardPresenter
    private var showingLend = true

    data class PinnedItem(val item: Item, val lat: Double, val lon: Double)

    private val lendPinnedItems = listOf(
        PinnedItem(Item("1", "Scientific Calculator", "Casio fx-991EX", "Good", "Juan Dela Cruz", true), 10.294773, 123.880927),
        PinnedItem(Item("2", "USB-C Charger", "65W Anker fast charge", "Like new", "Maria Santos", true), 10.295074831197619, 123.88132778783094),
        PinnedItem(Item("3", "Foldable Umbrella", "Black, compact", "Good", "Carlos Reyes", true), 10.296017319104132, 123.88063727049216),
        PinnedItem(Item("4", "Extension Cord", "3-socket 5m white", "Good", "Ana Torres", true), 10.295440475022108, 123.8798676216395),
        PinnedItem(Item("5", "Whiteboard Markers", "4-color Pilot set", "New", "Pedro Lim", true), 10.294842265220101, 123.88020781126089),
        PinnedItem(Item("6", "Laptop Stand", "Adjustable aluminum", "Like new", "Sofia Garcia", true), 10.294505178250203, 123.88055041357373)
    )

    private val requestPinnedItems = listOf(
        PinnedItem(Item("7", "Laptop Charger", "Need for 2 hours, any brand", "Any", "Lei Mendoza", true), 10.295606967326217, 123.88065912942857),
        PinnedItem(Item("8", "30cm Ruler", "For drafting class today", "Any", "Rose Gomez", true), 10.295934630960511, 123.88013699829055),
        PinnedItem(Item("9", "Earphones", "Needed for online exam", "Any", "Mark Villanueva", true), 10.295793027627596, 123.87954458027785),
        PinnedItem(Item("10", "Ballpen Blue", "Need 2 pcs for exam", "Any", "Tricia Bueno", true), 10.295267777479426, 123.87968682754273)
    )

    private var activeMarkers: MutableList<Marker> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this))
        setContentView(R.layout.activity_dashboard)

        mapView          = findViewById(R.id.mapView)
        rvItems          = findViewById(R.id.rvItems)
        tvEmpty          = findViewById(R.id.tvEmpty)
        btnPostItem      = findViewById(R.id.btnPostItem)
        btnTabLend       = findViewById(R.id.btnTabLend)
        btnTabRequest    = findViewById(R.id.btnTabRequest)
        navDashboard     = findViewById(R.id.navDashboard)
        navNotifications = findViewById(R.id.navNotifications)
        navProfile       = findViewById(R.id.navProfile)
        etSearch         = findViewById(R.id.etSearch)

        adapter = ItemAdapter(lendPinnedItems.map { it.item }) { item -> presenter.onItemClicked(item.id) }
        rvItems.layoutManager = LinearLayoutManager(this)
        rvItems.adapter = adapter

        presenter = DashboardPresenter(this, this)

        setupMap()

        btnPostItem.setOnClickListener { presenter.onPostItemClicked() }

        btnTabLend.setOnClickListener {
            showingLend = true
            setTabActive(btnTabLend, btnTabRequest)
            etSearch.setText("")
            filterAndDisplay("")
        }

        btnTabRequest.setOnClickListener {
            showingLend = false
            setTabActive(btnTabRequest, btnTabLend)
            etSearch.setText("")
            filterAndDisplay("")
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterAndDisplay(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        navNotifications.setOnClickListener { presenter.onNotificationsClicked() }
        navProfile.setOnClickListener { presenter.onProfileClicked() }
    }

    private fun filterAndDisplay(query: String) {
        val source = if (showingLend) lendPinnedItems else requestPinnedItems
        val filtered = if (query.isEmpty()) source
        else source.filter {
            it.item.title.contains(query, ignoreCase = true) ||
                    it.item.ownerUsername.contains(query, ignoreCase = true) ||
                    it.item.description.contains(query, ignoreCase = true)
        }

        if (filtered.isEmpty()) {
            rvItems.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            rvItems.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE
            adapter.updateItems(filtered.map { it.item })
        }

        activeMarkers.forEach { mapView.overlays.remove(it) }
        activeMarkers.clear()

        filtered.forEach { pinned ->
            val marker = Marker(mapView)
            marker.position = GeoPoint(pinned.lat, pinned.lon)
            marker.title = pinned.item.title
            marker.snippet = "${pinned.item.description} • ${pinned.item.ownerUsername}"
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            marker.setOnMarkerClickListener { m, _ ->
                m.showInfoWindow()
                val idx = filtered.indexOfFirst { it.item.id == pinned.item.id }
                if (idx >= 0) rvItems.smoothScrollToPosition(idx)
                true
            }
            mapView.overlays.add(marker)
            activeMarkers.add(marker)
        }
        mapView.invalidate()
    }

    private fun setTabActive(active: Button, inactive: Button) {
        active.setBackgroundResource(R.drawable.tab_active)
        active.setTextColor(0xFFFFFFFF.toInt())
        inactive.setBackgroundResource(R.drawable.tab_inactive)
        inactive.setTextColor(0xFFA78BFA.toInt())
    }

    private fun setupMap() {
        mapView.setTileSource(TileSourceFactory.MAPNIK)
        mapView.setMultiTouchControls(true)
        val center = GeoPoint(10.295343, 123.880887)
        mapView.controller.setZoom(18.5)
        mapView.controller.setCenter(center)
        filterAndDisplay("")
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
        presenter.loadItems()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun showItems(items: List<Item>) {
        filterAndDisplay(etSearch.text.toString())
    }

    override fun showEmpty() {
        rvItems.visibility = View.GONE
        tvEmpty.visibility = View.VISIBLE
    }

    override fun navigateToPostItem() { startActivity(Intent(this, PostItemActivity::class.java)) }
    override fun navigateToProfile() { startActivity(Intent(this, ProfileActivity::class.java)) }
    override fun navigateToNotifications() { startActivity(Intent(this, NotificationsActivity::class.java)) }
    override fun navigateToRequest(itemId: String) {
        startActivity(Intent(this, RequestActivity::class.java).putExtra("item_id", itemId))
    }
    override fun logout() { startActivity(Intent(this, LoginActivity::class.java)); finish() }
}