package com.journey.app.modules.starttrip.ui

import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.location.Location
import android.os.Bundle
import android.text.Html
import android.view.Gravity
import android.view.View
import android.widget.AdapterView
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import com.journey.app.R
import com.journey.app.appcomponents.base.BaseActivity
import com.journey.app.appcomponents.utility.location.LocationManager
import com.journey.app.appcomponents.utility.location.LocationPermissionHandler.Companion.REQUEST_PERMISSION_LOCATION
import com.journey.app.databinding.ActivityStartTripBinding
import com.journey.app.modules.data.DBHelper
import com.journey.app.modules.data.TripModel
import com.journey.app.modules.starttrip.data.model.SpinnerPurposeModel
import com.journey.app.modules.starttrip.data.viewmodel.StartTripVM
import com.journey.app.modules.tripstarted.ui.TripStartedActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


class StartTripActivity : BaseActivity<ActivityStartTripBinding>(R.layout.activity_start_trip),
    LocationManager.EventCallback {
  private val viewModel: StartTripVM by viewModels<StartTripVM>()

  private val locationManager: LocationManager = LocationManager(this)
  private var latitude: String = "a"
  private var longitude: String = "a"
  private val REQUEST_CODE_TRIP_STARTED_ACTIVITY: Int = 729
  private lateinit var edPurpose: EditText
  private lateinit var dbHelper: DBHelper


  override fun onInitialized(): Unit {
    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    viewModel.navArguments = intent.extras?.getBundle("bundle")
    binding.startTripVM = viewModel
    locationManager.initLocationUpdates()
    edPurpose = findViewById(R.id.etPurpose)
    dbHelper =DBHelper(this)
      viewModel.spinnerPurposedropList.value = mutableListOf(
          SpinnerPurposeModel("Visit to Client"),
          SpinnerPurposeModel("Visit to Warehouse"),
          SpinnerPurposeModel("Visit to Bank"),
          SpinnerPurposeModel("Other"),
      )
      val spinnerPurposedropAdapter =
          SpinnerPurposedropAdapter(this,R.layout.spinner_item,viewModel.spinnerPurposedropList.value?:
          mutableListOf())
    binding.spinnerPurposedrop.adapter = spinnerPurposedropAdapter
  }


  override fun setUpClicks(): Unit {

    binding.spinnerPurposedrop.onItemSelectedListener = object :
      AdapterView.OnItemSelectedListener {
      override fun onItemSelected(
        parent: AdapterView<*>,
        view: View, position: Int, id: Long
      ) {

        when (binding.spinnerPurposedrop.selectedItemId) {
            0L -> {
              binding.txtEnterpurposeo.text = "Enter Name of Client"
            }
            1L -> {
              binding.txtEnterpurposeo.text = "Enter Name of Warehouse"
            }
            2L -> {
              binding.txtEnterpurposeo.text = "Enter Name of Bank"
            }
            else -> {
              binding.txtEnterpurposeo.text = "Enter description"
            }
        }
      }

      override fun onNothingSelected(parent: AdapterView<*>) {
        // write code to perform some action
      }
    }
    binding.imageStartTripButton.setOnClickListener {
      val dropSelected : SpinnerPurposeModel = binding.spinnerPurposedrop.selectedItem as SpinnerPurposeModel
      val dropReason = dropSelected.itemName
      Toast.makeText(this, dropReason , Toast.LENGTH_LONG).show()
      val purpose = edPurpose.text.toString()
      val purposeUpdated = "$dropReason : $purpose";
      if (purpose.isEmpty() ) {
        Toast.makeText(this, "Please enter required fields", Toast.LENGTH_SHORT).show()

      } else if(isTripAlreadyStarted()){
        Toast.makeText(this, "End the existing trip first.", Toast.LENGTH_SHORT).show()
      }
      else{
        val builder = AlertDialog.Builder(this )

        //builder.setMessage("")
        builder.setMessage(Html.fromHtml("<font color='#0e5b48'>Are you sure you want to start this trip?</font>"))
        builder.setCancelable(true)

        builder.setPositiveButton("Yes"){ dialog, _ ->
          val std = getValue(purposeUpdated)
          var status : Long = if(std.startLati != "a"){
            dbHelper.startTrip(std)
          } else{
            -3;
          }
          val temp : Long = -3;
          //check insert success or not
          if (status > -1) {
            Toast.makeText(this, "Trip started", Toast.LENGTH_LONG).show()
            val destIntent = TripStartedActivity.getIntent(this, null)
            startActivityForResult(destIntent, REQUEST_CODE_TRIP_STARTED_ACTIVITY)
          } else if(status == temp) {
            Toast.makeText(this, "Waiting for location update. Please try after some time", Toast.LENGTH_LONG).show()
          }else
          {
            Toast.makeText(this, "Trip not started", Toast.LENGTH_LONG).show()
          }
        }
        builder.setNegativeButton("No"){ dialog, _ ->
          dialog.dismiss()
        }
        val alert = builder.create()
        alert.show()
        val pbutton = alert.getButton(DialogInterface.BUTTON_POSITIVE)
        pbutton.setTextColor(ContextCompat.getColor(this ,R.color.white))
        pbutton.setBackgroundColor(ContextCompat.getColor(this , R.color.teal_900))

        val nbutton = alert.getButton(DialogInterface.BUTTON_NEGATIVE)
        nbutton.setTextColor(ContextCompat.getColor(this ,R.color.red_800))
        pbutton.gravity = Gravity.CENTER
        nbutton.gravity = Gravity.CENTER


      }
    }
    binding.imageArrowleft.setOnClickListener {
      finish()
    }
  }
  private fun Date.toString(format: String, locale: Locale = Locale.getDefault()): String {
    val formatter = SimpleDateFormat(format, locale)
    return formatter.format(this)
  }

  private fun getCurrentDateTime(): Date {
    return Calendar.getInstance().time
  }
  private fun getValue(purpose : String) : TripModel {
    val currDateTime = getCurrentDateTime().toString("dd/MM/yyyy HH:mm:ss")

    if(latitude == "a"){
      locationManager.resumeLocationUpdates()
    }
    if(latitude == "a"){
      Toast.makeText(this , "Unable to fetch location. Please wait for few seconds on this page and re-Submit the request" , Toast.LENGTH_LONG)
    }

    val trp = TripModel(purpose = purpose , startTime = currDateTime , startLong = longitude , startLati = latitude)
    return trp;
  }
  private fun isTripAlreadyStarted() : Boolean{

    val lastTrip = dbHelper.getLastTrip()
    if(lastTrip.endLati == "Yet To End"  ){
      return true
    }
    return false;
  }

  override fun onResume(): Unit {
    super.onResume()
    locationManager.resumeLocationUpdates()
  }

  override fun onPause(): Unit {
    super.onPause()
    locationManager.stopLocationUpdates()
  }

  override fun onLocationUpdate(location: Location): Unit {
    latitude = location.latitude.toString()
    longitude = location.longitude.toString()
  }

  override fun getActivitySrc(): Any = this

  override fun onActivityResult(
    requestCode: Int,
    resultCode: Int,
    `data`: Intent?
  ): Unit {
    super.onActivityResult(requestCode,resultCode,data)
    locationManager.onActivityResult(requestCode, resultCode, data)
  }

  override fun onRequestPermissionsResult(
    requestCode: Int,
    permissions: Array<String>,
    grantResults: IntArray
  ): Unit {
    super.onRequestPermissionsResult(requestCode,permissions,grantResults)
    when(requestCode) {
      REQUEST_PERMISSION_LOCATION -> {
        locationManager.onRequestPermissionsResult(requestCode, permissions, grantResults)
      }
    }
  }

  companion object {
    const val TAG: String = "START_TRIP_ACTIVITY"


    fun getIntent(context: Context, bundle: Bundle?): Intent {
      val destIntent = Intent(context, StartTripActivity::class.java)
      destIntent.putExtra("bundle", bundle)
      return destIntent
    }
  }
}
