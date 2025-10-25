package com.journey.app.modules.viewtrip.`data`.model

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String

data class ViewTripRowModel(
    /**
     * TODO Replace with dynamic value
     */
    var txtRecyclerView: String? =
        MyApp.getInstance().resources.getString(R.string.msg_28_8678_77_878)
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
    var txtObjectAdapter: String? =
        MyApp.getInstance().resources.getString(R.string.msg_28_8678_77_878)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtEndLocation: String? = MyApp.getInstance().resources.getString(R.string.lbl_end_location)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtTimeOne: String? = MyApp.getInstance().resources.getString(R.string.lbl_sample_time_end)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtStopTime: String? = MyApp.getInstance().resources.getString(R.string.lbl_stop_time)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtDistance: String? = MyApp.getInstance().resources.getString(R.string.lbl_sample_distance)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtDistanceTravel: String? =
        MyApp.getInstance().resources.getString(R.string.msg_distance_travel)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtDuration: String? = MyApp.getInstance().resources.getString(R.string.lbl_sample_duration)
    ,
    /**
     * TODO Replace with dynamic value
     */
    var txtTravelDuration: String? =
        MyApp.getInstance().resources.getString(R.string.lbl_travel_duration)

)
