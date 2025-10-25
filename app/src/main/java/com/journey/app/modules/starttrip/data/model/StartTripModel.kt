package com.journey.app.modules.starttrip.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class StartTripModel(
  /**
   * TODO Replace with dynamic value
   */
  var txtNewTrip: String? = MyApp.getInstance().resources.getString(R.string.lbl_new_trip)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtEnterpurposeo: String? =
      MyApp.getInstance().resources.getString(R.string.msg_enter_purpose_o)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtStartTrip: String? = MyApp.getInstance().resources.getString(R.string.lbl_start_trip)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var etPurposeValue: String? = null
)
