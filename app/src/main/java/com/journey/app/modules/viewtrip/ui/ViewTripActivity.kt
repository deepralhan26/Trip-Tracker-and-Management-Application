package com.journey.app.modules.viewtrip.ui

import com.journey.app.modules.data.DBHelper
import com.journey.app.R
import android.annotation.SuppressLint
import android.app.DatePickerDialog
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
import com.journey.app.modules.home.ui.HomeActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ViewTripActivity : AppCompatActivity() {
  private var adapter: ViewTripAdapter? = null
  private lateinit var submitButton: ImageView
  private lateinit var recyclerView: RecyclerView
  private lateinit var dbHelper: DBHelper
  private lateinit var btnDatePicker: Button
  private lateinit var tvSelectedDate: TextView
  private val calendar = Calendar.getInstance()
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    dbHelper = DBHelper(this)
    setContentView(R.layout.activity_view_trip)
    recyclerView = findViewById(R.id.recyclerViewTrip)
    recyclerView.layoutManager= LinearLayoutManager(this)
    adapter = ViewTripAdapter()
    recyclerView.adapter = adapter
    submitButton = findViewById(R.id.imageArrowleft)
    viewTrip()
    btnDatePicker = findViewById(R.id.buttonDatePicker)
    tvSelectedDate = findViewById(R.id.selectedDate)
    submitButton.setOnClickListener {
      val intent = Intent(this, HomeActivity::class.java)
      startActivity(intent)
    }
    btnDatePicker.setOnClickListener {
      showDatePicker()
    }


  }
  private fun showDatePicker() {
    // Create a DatePickerDialog
    val datePickerDialog = DatePickerDialog(
      this, {DatePicker, year: Int, monthOfYear: Int, dayOfMonth: Int ->
        // Create a new Calendar instance to hold the selected date
        val selectedDate = Calendar.getInstance()
        // Set the selected date using the values received from the DatePicker dialog
        selectedDate.set(year, monthOfYear, dayOfMonth)
        // Create a SimpleDateFormat to format the date as "dd/MM/yyyy"
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        // Format the selected date into a string
        val formattedDate = dateFormat.format(selectedDate.time)
        // Update the TextView to display the selected date with the "Selected Date: " prefix
        tvSelectedDate.text = "$formattedDate"
        viewTripDate(formattedDate)

      },
      calendar.get(Calendar.YEAR),
      calendar.get(Calendar.MONTH),
      calendar.get(Calendar.DAY_OF_MONTH)
    )
    // Show the DatePicker dialog
    datePickerDialog.show()
  }
  private fun viewTrip() {
    val stdList = dbHelper.getAllTrips()
    Log.e("listSize", " ${stdList.size}")
    adapter?.addItems(stdList)
  }
  private fun viewTripDate(date : String){
    val stdList = dbHelper.getAllTripsOnDate(date)
    Log.e("listSize", " ${stdList.size}")
    adapter?.addItems(stdList)
  }
}


