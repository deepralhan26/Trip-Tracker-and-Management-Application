package com.journey.app.modules.tripstarted.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class TripStartedModel(
  /**
   * TODO Replace with dynamic value
   */
  var txtNewTrip: String? = MyApp.getInstance().resources.getString(R.string.lbl_new_trip)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtEnterPurpose: String? = MyApp.getInstance().resources.getString(R.string.lbl_enter_purpose)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtLockedPurpose: String? = MyApp.getInstance().resources.getString(R.string.lbl_purpose)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtLatLongStart: String? = MyApp.getInstance().resources.getString(R.string.lbl_sample_coordinates_short)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtStartLocation: String? =
      MyApp.getInstance().resources.getString(R.string.lbl_start_location)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtTime: String? = MyApp.getInstance().resources.getString(R.string.lbl_sample_time_start)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtStartTime: String? = MyApp.getInstance().resources.getString(R.string.lbl_start_time)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtStopTrip: String? = MyApp.getInstance().resources.getString(R.string.lbl_stop_trip)

)
