package com.journey.app.network

import com.journey.app.network.models.createtrackactivity.CreateTrackActivityRequest
import com.journey.app.network.models.createtrackactivity.CreateTrackActivityResponse
import com.journey.app.network.models.createvalidateuser.CreateValidateUserRequest
import com.journey.app.network.models.createvalidateuser.CreateValidateUserResponse
import kotlin.String
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface RetrofitServices {
  @POST("/api/track-activity")
  suspend fun createTrackActivity(@Body createTrackActivityRequest: CreateTrackActivityRequest?):
      CreateTrackActivityResponse

  @POST("/api/validate-user")
  suspend fun createValidateUser(@Header("Content-type") contentType: String?, @Body
      createValidateUserRequest: CreateValidateUserRequest?): CreateValidateUserResponse
}

const val BASE_URL: String = "https://api.example.com"
