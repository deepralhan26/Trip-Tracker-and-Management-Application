package com.journey.app.modules.home.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatDelegate
import com.journey.app.modules.data.*
import com.journey.app.R
import com.journey.app.appcomponents.base.BaseActivity
import com.journey.app.appcomponents.utility.PreferenceHelper
import com.journey.app.databinding.ActivityHomeBinding
import com.journey.app.modules.home.`data`.viewmodel.HomeVM
import com.journey.app.modules.login.ui.LoginActivity
import com.journey.app.modules.starttrip.ui.StartTripActivity
import com.journey.app.modules.tripstarted.ui.TripStartedActivity
import com.journey.app.modules.viewtrip.ui.ViewTripActivity
import org.koin.core.get
import kotlin.Int
import kotlin.String
import kotlin.Unit


class HomeActivity : BaseActivity<ActivityHomeBinding> (R.layout.activity_home) {
  private val viewModel: HomeVM by viewModels<HomeVM>()

  private val REQUEST_CODE_START_TRIP_ACTIVITY: Int = 270


  private val REQUEST_CODE_VIEW_TRIP_ACTIVITY: Int = 515


  private val REQUEST_CODE_LOGIN_ACTIVITY: Int = 558
//  override fun onInitialized(): Unit {
//
//    viewModel.navArguments = intent.extras?.getBundle("bundle")
//    binding.homeVM = viewModel
//    checkStatus()
//
//  }
override fun onInitialized() : Unit{
  AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
  viewModel.navArguments = intent.extras?.getBundle("bundle")
  binding.homeVM = viewModel
  checkStatus()
}

  private fun checkStatus()  {
    val dbHelper = DBHelper(this)
    var text = findViewById<TextView>(R.id.txtStartnewTrip)
    val lastTrip = dbHelper.getLastTrip()
    if(lastTrip.endLati != "Yet To End" ||lastTrip.endLati == "dummy obj") {
      text.text = "Start Trip"
      binding.homeVM?.homeModel?.value?.txtStartnewTrip = "Start Trip"
    }else{
      text.text = "End Trip"
      binding.homeVM?.homeModel?.value?.txtStartnewTrip = "End Trip"
    }
    val name = findViewById<TextView>(R.id.txtGroupOne)
    val email = viewModel.getLoggedInEmail()
    name.text = "Hi $email !"
    binding.homeVM?.homeModel?.value?.txtGroupOne = "Hi $email !"


  }

  override fun setUpClicks(): Unit {
    binding.linearRowarrowright.setOnClickListener {
      val dbHelper = DBHelper(this)
      val lastTrip = dbHelper.getLastTrip()
      if(lastTrip.endLati != "Yet To End" ||lastTrip.endLati == "dummy obj"){
        val destIntent = StartTripActivity.getIntent(this, null)
        startActivityForResult(destIntent, REQUEST_CODE_START_TRIP_ACTIVITY)
      }else{
        val intent = Intent(this, TripStartedActivity::class.java)
        startActivity(intent)
      }

    }
    binding.linearRowarrowrightOne.setOnClickListener {
      val intent = Intent(this, ViewTripActivity::class.java)
      startActivity(intent)
    }
    binding.linearRowarrowrightTwo.setOnClickListener {
      val destIntent = LoginActivity.getIntent(this, null)
      startActivityForResult(destIntent, REQUEST_CODE_LOGIN_ACTIVITY)
    }
  }

  companion object {
    const val TAG: String = "HOME_ACTIVITY"


    fun getIntent(context: Context, bundle: Bundle?): Intent {
      val destIntent = Intent(context, HomeActivity::class.java)
      destIntent.putExtra("bundle", bundle)
      return destIntent
    }
  }
}
