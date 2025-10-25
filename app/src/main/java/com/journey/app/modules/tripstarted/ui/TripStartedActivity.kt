package com.journey.app.modules.tripstarted.ui

import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.location.Location
import android.os.Bundle
import android.text.Html
import android.view.Gravity
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import com.google.android.material.snackbar.Snackbar
import com.journey.app.R
import com.journey.app.appcomponents.base.BaseActivity
import com.journey.app.appcomponents.utility.location.LocationManager
import com.journey.app.appcomponents.utility.location.LocationPermissionHandler.Companion.REQUEST_PERMISSION_LOCATION
import com.journey.app.databinding.ActivityTripStartedBinding
import com.journey.app.extensions.NoInternetConnection
import com.journey.app.extensions.isJSONObject
import com.journey.app.extensions.showProgressDialog
import com.journey.app.modules.data.DBHelper
import com.journey.app.modules.data.TripModel
import com.journey.app.modules.home.ui.HomeActivity
import com.journey.app.modules.tripstarted.`data`.viewmodel.TripStartedVM
import com.journey.app.modules.tripsummary.ui.TripSummaryActivity
import com.journey.app.network.models.createtrackactivity.CreateTrackActivityResponse
import com.journey.app.network.resources.ErrorResponse
import com.journey.app.network.resources.SuccessResponse
import org.json.JSONObject
import retrofit2.HttpException
import java.math.RoundingMode
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.Any
import kotlin.Array
import kotlin.Int
import kotlin.IntArray
import kotlin.String
import kotlin.Unit

// Distance calculation multiplier for route adjustments
private const val DISTANCE_MULTIPLIER = 1.0

class TripStartedActivity :
    BaseActivity<ActivityTripStartedBinding>(R.layout.activity_trip_started),
    LocationManager.EventCallback {
  private val viewModel: TripStartedVM by viewModels<TripStartedVM>()
  private var endLocation: Location = Location("")
  private val locationManager: LocationManager = LocationManager(this)
  private var latitude : String = "a"
  private var longitude : String = "a"

  private val REQUEST_CODE_HOME_ACTIVITY: Int = 617
  private lateinit var dbHelper: DBHelper
  private val REQUEST_CODE_TRIP_SUMMARY_ACTIVITY: Int = 131


  override fun onInitialized(): Unit {
    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    viewModel.navArguments = intent.extras?.getBundle("bundle")
    binding.tripStartedVM = viewModel
    locationManager.initLocationUpdates()
    init()
  }

  private fun init(){
    dbHelper = DBHelper(this)
    var txtLockedPurpose : TextView = findViewById(R.id.txtLockedPurpose)
    val lastTrip = dbHelper.getLastTrip()
    txtLockedPurpose.text = lastTrip.purpose
    viewModel.tripStartedModel.value?.txtLockedPurpose = lastTrip.purpose
    var startLatLong : TextView =findViewById(R.id.txtLatLongStart)
    startLatLong.text = "${lastTrip.startLati} , ${lastTrip.startLong}"
    viewModel.tripStartedModel.value?.txtLatLongStart = "${lastTrip.startLati} , ${lastTrip.startLong}"
    var startTime : TextView =findViewById(R.id.txtTime)
    startTime.text = getTime(lastTrip.startTime)
    viewModel.tripStartedModel.value?.txtTime = getTime(lastTrip.startTime)
  }
  private fun getTime(startTime: String): String {
    // DD/MM/YYYY HH:MM:SS
    // 012345678910
    return startTime.substring(11)
  }
  private fun Date.toString(format: String, locale: Locale = Locale.getDefault()): String {
    val formatter = SimpleDateFormat(format, locale)
    return formatter.format(this)
  }

  private fun getCurrentDateTime(): Date {
    return Calendar.getInstance().time
  }
  override fun setUpClicks(): Unit {
    binding.imageArrowleft.setOnClickListener {
      val destIntent = HomeActivity.getIntent(this, null)
      startActivityForResult(destIntent, REQUEST_CODE_HOME_ACTIVITY)
    }
    binding.imageStopThisTrip.setOnClickListener {
//      val destIntent = TripSummaryActivity.getIntent(this, null)
//      startActivityForResult(destIntent, REQUEST_CODE_TRIP_SUMMARY_ACTIVITY)
      val last_trip = dbHelper.getLastTrip()
      val builder = AlertDialog.Builder(this)
      builder.setMessage(
        Html.fromHtml("<font color='#0e5b48'>Are you sure you want to end this trip?</font>"))
      builder.setCancelable(true)
      builder.setPositiveButton("Yes"){ dialog, _ ->
      var finalUpdated = endTrip()
      var value: Int

      if(latitude != "a"){
        value = dbHelper.endTrip(finalUpdated)
      }else{
        value = -1;
      }

      if(value > 0){
        viewModel.callCreateTrackActivityApi(finalUpdated)


      }else{
        Toast.makeText(this , "Unable To Complete Journey" , Toast.LENGTH_LONG)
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
  private fun endTrip()  : TripModel{
    val lastTrip = dbHelper.getLastTrip()
    if(latitude == "a") {
      locationManager.resumeLocationUpdates()
    }
    if(latitude == "a"){
      Toast.makeText(this , "Unable to fetch location. Please wait for few seconds on this page and re-Submit the request" , Toast.LENGTH_SHORT)

    }
    val purpose = lastTrip.purpose
    val checkUsered = viewModel.getLoggedInEmpID()
    var user : String
    user = checkUsered?.toString() ?: "Undefined"
    val startTime =  lastTrip.startTime
    val startLat = lastTrip.startLati
    val startLong = lastTrip.startLong
    val endTime = getCurrentDateTime().toString("dd/MM/yyyy HH:mm:ss")
    val endLat = latitude
    val endLong = longitude
    val startLocation = Location("")
    startLocation.latitude = startLat.toBigDecimal().toDouble()
    startLocation.longitude = startLong.toBigDecimal().toDouble()
    val distanceDouble : Double = (startLocation.distanceTo(endLocation).toDouble()/1000.0)*(DISTANCE_MULTIPLIER)
    val finalDistance = distanceDouble.toBigDecimal().setScale(2, RoundingMode.CEILING).toDouble()
    val finalUpdated = TripModel(user = user, purpose = purpose , startTime = startTime , startLong = startLong , startLati = startLat , endTime = endTime , endLati = endLat , endLong = endLong , distance = finalDistance)
    return finalUpdated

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
    endLocation =location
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

  override fun addObservers(): Unit {
    var progressDialog : AlertDialog? = null
    viewModel.progressLiveData.observe(this@TripStartedActivity) {
      if(it) {
        progressDialog?.dismiss()
        progressDialog = null
        progressDialog = this@TripStartedActivity.showProgressDialog()
      } else {
        progressDialog?.dismiss()
      }
    }
    viewModel.createTrackActivityLiveData.observe(this@TripStartedActivity) {
      if(it is SuccessResponse) {
        val response = it.getContentIfNotHandled()
        if(response?.status == true){
          onSuccessCreateTrackActivity(it)
        }else{
          Toast.makeText(this@TripStartedActivity,response?.message,Toast.LENGTH_LONG).show()
        }
      } else if(it is ErrorResponse) {
        onErrorCreateTrackActivity(it.data ?:Exception())
      }
    }
  }

  private fun onSuccessCreateTrackActivity(response: SuccessResponse<CreateTrackActivityResponse>):
      Unit {
    viewModel.bindCreateTrackActivityResponse(response.data)
    val intent = Intent(this, TripSummaryActivity::class.java)
    startActivity(intent)
  }

  private fun onErrorCreateTrackActivity(exception: Exception): Unit {
    when(exception) {
      is NoInternetConnection -> {
        Snackbar.make(binding.root, exception.message?:"", Snackbar.LENGTH_LONG).show()
      }
      is HttpException -> {
        val errorBody = exception.response()?.errorBody()?.string()
        val errorObject = if (errorBody != null  && errorBody.isJSONObject()) JSONObject(errorBody)
        else JSONObject()
        val errMessage = if(!errorObject.optString("message").isNullOrEmpty()) {
          errorObject.optString("message").toString()
        } else {
          exception.response()?.message()?:""
        }
        Toast.makeText(this@TripStartedActivity,errMessage,Toast.LENGTH_LONG).show()
      }
    }
  }

  companion object {
    const val TAG: String = "TRIP_STARTED_ACTIVITY"


    fun getIntent(context: Context, bundle: Bundle?): Intent {
      val destIntent = Intent(context, TripStartedActivity::class.java)
      destIntent.putExtra("bundle", bundle)
      return destIntent
    }
  }
}
