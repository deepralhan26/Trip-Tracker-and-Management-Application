package com.journey.app.modules.home.`data`.viewmodel

import android.os.Bundle
import android.widget.TextView
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.journey.app.R
import com.journey.app.appcomponents.utility.PreferenceHelper
import com.journey.app.modules.data.DBHelper
import com.journey.app.modules.home.`data`.model.HomeModel
import org.koin.core.KoinComponent
import org.koin.core.inject

class HomeVM : ViewModel(), KoinComponent {
  val homeModel: MutableLiveData<HomeModel> = MutableLiveData(HomeModel())
  private val prefs: PreferenceHelper by inject()

  var navArguments: Bundle? = null
  fun getLoggedInEmail() : String?{

     return prefs.getEmail()
  }
}
