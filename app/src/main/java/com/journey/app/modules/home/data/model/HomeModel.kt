package com.journey.app.modules.home.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class HomeModel(
  /**
   * TODO Replace with dynamic value
   */
  var txtGroupOne: String? = MyApp.getInstance().resources.getString(R.string.lbl_hi_user)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtStartnewTrip: String? =
      MyApp.getInstance().resources.getString(R.string.lbl_start_new_trip)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtViewPastTrips: String? =
      MyApp.getInstance().resources.getString(R.string.lbl_view_past_trips)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtLogout: String? = MyApp.getInstance().resources.getString(R.string.lbl_logout)

)
