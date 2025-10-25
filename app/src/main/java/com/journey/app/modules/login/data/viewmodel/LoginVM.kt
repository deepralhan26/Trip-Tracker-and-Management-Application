package com.journey.app.modules.login.`data`.viewmodel

import android.os.Bundle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.journey.app.appcomponents.utility.PreferenceHelper
import com.journey.app.modules.login.`data`.model.LoginModel
import com.journey.app.network.models.createvalidateuser.CreateValidateUserRequest
import com.journey.app.network.models.createvalidateuser.CreateValidateUserResponse
import com.journey.app.network.repository.NetworkRepository
import com.journey.app.network.resources.Response
import kotlin.Boolean
import kotlinx.coroutines.launch
import org.koin.core.KoinComponent
import org.koin.core.inject

class LoginVM : ViewModel(), KoinComponent {
  val loginModel: MutableLiveData<LoginModel> = MutableLiveData(LoginModel())


  var navArguments: Bundle? = null


  val progressLiveData: MutableLiveData<Boolean> = MutableLiveData<Boolean>()

  private val networkRepository: NetworkRepository by inject()

  val createValidateUserLiveData: MutableLiveData<Response<CreateValidateUserResponse>> =
      MutableLiveData<Response<CreateValidateUserResponse>>()

  private val prefs: PreferenceHelper by inject()

  fun callCreateValidateUserApi() {
    viewModelScope.launch {
      progressLiveData.postValue(true)
      createValidateUserLiveData.postValue(
      networkRepository.createValidateUser(
      contentType = """application/json""",
          createValidateUserRequest = CreateValidateUserRequest(
          password = loginModel.value?.etControlsTextValue,
          email = loginModel.value?.etEmailOneValue)
      )
      )
      progressLiveData.postValue(false)
    }
  }

  fun bindCreateValidateUserResponse(response: CreateValidateUserResponse) {
    val loginModelValue = loginModel.value ?:LoginModel()
    prefs.setStatus(response.message)
    prefs.setUserID(response.data?.userId)
    prefs.setEMPCODE(response.data?.empCode)
    prefs.setEmail(response.data?.email)
    loginModel.value = loginModelValue
  }
}
