package com.journey.app.modules.tripsummary.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class TripSummaryModel(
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
  var txtLockedPurposeEND: String? = MyApp.getInstance().resources.getString(R.string.lbl_purpose)
  ,
  /**
   * TODO Replace with dynamic value
   */
  var txtTripSummary: String? = MyApp.getInstance().resources.getString(R.string.lbl_trip_summary)

)
