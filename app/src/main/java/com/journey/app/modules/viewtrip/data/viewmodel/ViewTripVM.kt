package com.journey.app.modules.viewtrip.`data`.viewmodel

import android.os.Bundle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.journey.app.modules.viewtrip.`data`.model.ViewTripModel
import com.journey.app.modules.viewtrip.`data`.model.ViewTripRowModel
import kotlin.collections.MutableList
import org.koin.core.KoinComponent

class ViewTripVM : ViewModel(), KoinComponent {
  val viewTripModel: MutableLiveData<ViewTripModel> = MutableLiveData(ViewTripModel())

  var navArguments: Bundle? = null

  val viewTripList: MutableLiveData<MutableList<ViewTripRowModel>> =
      MutableLiveData(mutableListOf())
}
