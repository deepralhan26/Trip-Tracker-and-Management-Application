package com.journey.app.modules.splashscene.ui

import android.os.Handler
import android.os.Looper
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatDelegate
import com.journey.app.R
import com.journey.app.appcomponents.base.BaseActivity
import com.journey.app.databinding.ActivitySplashSceneBinding
import com.journey.app.modules.home.ui.HomeActivity
import com.journey.app.modules.login.ui.LoginActivity
import com.journey.app.modules.splashscene.`data`.viewmodel.SplashSceneVM
import kotlin.String
import kotlin.Unit

class SplashSceneActivity : BaseActivity<ActivitySplashSceneBinding>(R.layout.activity_splash_scene)
    {
  private val viewModel: SplashSceneVM by viewModels<SplashSceneVM>()

  override fun onInitialized(): Unit {
    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    viewModel.navArguments = intent.extras?.getBundle("bundle")
    binding.splashSceneVM = viewModel
    Handler(Looper.getMainLooper()).postDelayed( {
      val destIntent = LoginActivity.getIntent(this, null)
     //val destIntent2 = HomeActivity.getIntent(this , null)
      startActivity(destIntent)
      finish()
      }, 0)
    }

    override fun setUpClicks(): Unit {
    }

    companion object {
      const val TAG: String = "SPLASH_SCENE_ACTIVITY"

    }
  }
