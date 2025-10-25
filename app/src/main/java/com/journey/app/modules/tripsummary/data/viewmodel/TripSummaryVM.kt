package com.journey.app.modules.tripsummary.`data`.viewmodel

import android.os.Bundle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.journey.app.modules.tripsummary.`data`.model.TripSummaryModel
import com.journey.app.modules.tripsummary.`data`.model.TripSummaryRowModel
import kotlin.collections.MutableList
import org.koin.core.KoinComponent

class TripSummaryVM : ViewModel(), KoinComponent {
  val tripSummaryModel: MutableLiveData<TripSummaryModel> = MutableLiveData(TripSummaryModel())

  var navArguments: Bundle? = null

  val tripSummaryList: MutableLiveData<MutableList<TripSummaryRowModel>> =
      MutableLiveData(mutableListOf())
}
