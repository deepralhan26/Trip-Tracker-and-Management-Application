package com.journey.app.modules.tripsummary.ui

import com.journey.app.modules.data.DBHelper
import com.journey.app.R
import android.annotation.SuppressLint
import android.content.Intent
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView
import androidx.appcompat.app.AppCompatDelegate
import com.journey.app.modules.data.TripModel
import com.journey.app.modules.home.ui.HomeActivity

class TripSummaryActivity : AppCompatActivity() {
  private var adapter: TripSummaryAdapter? = null
  private lateinit var submitButton: ImageView
  private lateinit var recyclerView: RecyclerView
  private lateinit var dbHelper: DBHelper
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    dbHelper = DBHelper(this)
    setContentView(R.layout.activity_trip_summary)
    recyclerView = findViewById(R.id.recyclerViewTripSummary)
    val lastTrip = dbHelper.getLastTrip()

    val purposeLocked = findViewById<TextView>(R.id.txtLockedPurposeEND)
    purposeLocked.text = lastTrip.purpose
    recyclerView.layoutManager= LinearLayoutManager(this)
    adapter = TripSummaryAdapter()
    recyclerView.adapter = adapter
    submitButton = findViewById(R.id.imageArrowleft)
    viewTrip()
    submitButton.setOnClickListener {
      val intent = Intent(this, HomeActivity::class.java)
      startActivity(intent)
    }
  }
  private fun viewTrip() {
    val lastTrip = dbHelper.getLastTrip()
    val stdList = ArrayList<TripModel> ()
    stdList.add(lastTrip)
    Log.e("listSize", " ${stdList.size}")
    adapter?.addItems(stdList)
  }
}


