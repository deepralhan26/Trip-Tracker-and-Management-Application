package com.journey.app.modules.tripsummary.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class TripSummaryRowModel(
  /**
   * TODO Replace with dynamic value
   */
  var txtStartLatLong: String? = MyApp.getInstance().resources.getString(R.string.lbl_sample_coordinates_short)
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

)
