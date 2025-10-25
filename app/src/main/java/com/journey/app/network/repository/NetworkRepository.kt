package com.journey.app.network.repository

import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import com.journey.app.extensions.NoInternetConnection
import com.journey.app.extensions.isOnline
import com.journey.app.network.RetrofitServices
import com.journey.app.network.models.createtrackactivity.CreateTrackActivityRequest
import com.journey.app.network.models.createtrackactivity.CreateTrackActivityResponse
import com.journey.app.network.models.createvalidateuser.CreateValidateUserRequest
import com.journey.app.network.models.createvalidateuser.CreateValidateUserResponse
import com.journey.app.network.resources.ErrorResponse
import com.journey.app.network.resources.Response
import com.journey.app.network.resources.SuccessResponse
import java.lang.Exception
import kotlin.String
import org.koin.core.KoinComponent
import org.koin.core.inject

class NetworkRepository : KoinComponent {
  private val retrofitServices: RetrofitServices by inject()

  private val errorMessage: String = "Something went wrong."

  suspend fun createTrackActivity(createTrackActivityRequest: CreateTrackActivityRequest?):
      Response<CreateTrackActivityResponse> = try {
    val isOnline = MyApp.getInstance().isOnline()
    if(isOnline) {
      SuccessResponse(retrofitServices.createTrackActivity(createTrackActivityRequest))
    } else {
      val internetException =
          NoInternetConnection(MyApp.getInstance().getString(R.string.no_internet_connection))
      ErrorResponse(internetException.message ?:errorMessage, internetException)
    }
  } catch(e:Exception) {
    e.printStackTrace()
    ErrorResponse(e.message ?:errorMessage, e)
  }

  suspend fun createValidateUser(contentType: String?,
      createValidateUserRequest: CreateValidateUserRequest?): Response<CreateValidateUserResponse> =
      try {
    val isOnline = MyApp.getInstance().isOnline()
    if(isOnline) {
      SuccessResponse(retrofitServices.createValidateUser(contentType, createValidateUserRequest))
    } else {
      val internetException =
          NoInternetConnection(MyApp.getInstance().getString(R.string.no_internet_connection))
      ErrorResponse(internetException.message ?:errorMessage, internetException)
    }
  } catch(e:Exception) {
    e.printStackTrace()
    ErrorResponse(e.message ?:errorMessage, e)
  }
}
