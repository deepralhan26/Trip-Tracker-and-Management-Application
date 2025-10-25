package com.journey.app.modules.starttrip.`data`.viewmodel

import android.os.Bundle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.journey.app.modules.starttrip.data.model.SpinnerPurposeModel
import com.journey.app.modules.starttrip.`data`.model.StartTripModel
import org.koin.core.KoinComponent

class StartTripVM : ViewModel(), KoinComponent {
  val startTripModel: MutableLiveData<StartTripModel> = MutableLiveData(StartTripModel())
  val spinnerPurposedropList: MutableLiveData<MutableList<SpinnerPurposeModel>> =
    MutableLiveData()
  var navArguments: Bundle? = null
}
