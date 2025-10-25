package com.journey.app.modules.login.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.snackbar.Snackbar
import com.journey.app.R
import com.journey.app.appcomponents.base.BaseActivity
import com.journey.app.appcomponents.di.MyApp
import com.journey.app.databinding.ActivityLoginBinding
import com.journey.app.extensions.NoInternetConnection
import com.journey.app.extensions.hideKeyboard
import com.journey.app.extensions.isJSONObject
import com.journey.app.extensions.isValidEmail
import com.journey.app.extensions.showProgressDialog
import com.journey.app.modules.home.ui.HomeActivity
import com.journey.app.modules.login.`data`.viewmodel.LoginVM
import com.journey.app.network.models.createvalidateuser.CreateValidateUserResponse
import com.journey.app.network.resources.ErrorResponse
import com.journey.app.network.resources.SuccessResponse
import java.lang.Exception
import kotlin.Int
import kotlin.String
import kotlin.Unit
import org.json.JSONObject
import retrofit2.HttpException

class LoginActivity : BaseActivity<ActivityLoginBinding>(R.layout.activity_login) {
  private val viewModel: LoginVM by viewModels<LoginVM>()

  private val REQUEST_CODE_HOME_ACTIVITY: Int = 505

  override fun onInitialized(): Unit {
    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    viewModel.navArguments = intent.extras?.getBundle("bundle")
    binding.loginVM = viewModel
  }

  override fun setUpClicks(): Unit {
    binding.btnLogInOne.setOnClickListener {
      this@LoginActivity.hideKeyboard()
      viewModel.callCreateValidateUserApi()
    }
  }

  override fun addObservers() {
    var progressDialog : AlertDialog? = null
    viewModel.progressLiveData.observe(this@LoginActivity) {
      if(it) {
        progressDialog?.dismiss()
        progressDialog = null
        progressDialog = this@LoginActivity.showProgressDialog()
      } else  {
        progressDialog?.dismiss()
      }
    }
    viewModel.createValidateUserLiveData.observe(this@LoginActivity) {
      if(it is SuccessResponse) {
        if(it.data.status == true){
          val response = it.getContentIfNotHandled()
          onSuccessCreateValidateUser(it)
        }else{
          Toast.makeText(this@LoginActivity,it.data.message,Toast.LENGTH_LONG).show()
        }

      } else if(it is ErrorResponse)  {
        onErrorCreateValidateUser(it.data ?:Exception())
      }
    }
  }


  private fun onSuccessCreateValidateUser(response: SuccessResponse<CreateValidateUserResponse>) {

    viewModel.bindCreateValidateUserResponse(response.data)
    val destIntent = HomeActivity.getIntent(this, null)
    startActivityForResult(destIntent, REQUEST_CODE_HOME_ACTIVITY)
  }

  private fun onErrorCreateValidateUser(exception: Exception) {
    when(exception) {
      is NoInternetConnection -> {
        Snackbar.make(binding.root, exception.message?:"", Snackbar.LENGTH_LONG).show()
      }
      is HttpException -> {
        val errorBody = exception.response()?.errorBody()?.string()
        val errorObject = if (errorBody != null  && errorBody.isJSONObject()) JSONObject(errorBody)
            else JSONObject()
        Toast.makeText(this@LoginActivity,"SERVER ERROR ",Toast.LENGTH_LONG).show()
      }
    }
  }

  companion object {
    const val TAG: String = "LOGIN_ACTIVITY"


    fun getIntent(context: Context, bundle: Bundle?): Intent {
      val destIntent = Intent(context, LoginActivity::class.java)
      destIntent.putExtra("bundle", bundle)
      return destIntent
    }
  }
}
