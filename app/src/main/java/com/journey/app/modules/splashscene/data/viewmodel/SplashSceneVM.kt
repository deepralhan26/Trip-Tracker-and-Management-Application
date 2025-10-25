package com.journey.app.modules.splashscene.`data`.viewmodel

import android.os.Bundle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.journey.app.modules.splashscene.`data`.model.SplashSceneModel
import org.koin.core.KoinComponent

class SplashSceneVM : ViewModel(), KoinComponent {
  val splashSceneModel: MutableLiveData<SplashSceneModel> = MutableLiveData(SplashSceneModel())

  var navArguments: Bundle? = null
}
