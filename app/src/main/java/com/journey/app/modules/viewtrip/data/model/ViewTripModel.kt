package com.journey.app.modules.viewtrip.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class ViewTripModel(
    /**
     * TODO Replace with dynamic value
     */
    var txtPastJourneys: String? =
        MyApp.getInstance().resources.getString(R.string.lbl_past_journey_s)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtDate: String? = MyApp.getInstance().resources.getString(R.string.lbl_date)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var etGroupThreeValue: String? = null
)
