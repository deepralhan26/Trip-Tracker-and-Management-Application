package com.journey.app.modules.tripstarted.`data`.viewmodel

import android.os.Bundle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.journey.app.appcomponents.utility.PreferenceHelper
import com.journey.app.modules.data.TripModel
import com.journey.app.modules.tripstarted.`data`.model.TripStartedModel
import com.journey.app.network.models.createtrackactivity.CreateTrackActivityRequest
import com.journey.app.network.models.createtrackactivity.CreateTrackActivityResponse
import com.journey.app.network.repository.NetworkRepository
import com.journey.app.network.resources.Response
import kotlin.Boolean
import kotlinx.coroutines.launch
import org.koin.core.KoinComponent
import org.koin.core.inject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date

class TripStartedVM : ViewModel(), KoinComponent {
  val tripStartedModel: MutableLiveData<TripStartedModel> = MutableLiveData(TripStartedModel())


  var navArguments: Bundle? = null


  val progressLiveData: MutableLiveData<Boolean> = MutableLiveData<Boolean>()

  private val networkRepository: NetworkRepository by inject()

  private val prefs: PreferenceHelper by inject()

  val createTrackActivityLiveData: MutableLiveData<Response<CreateTrackActivityResponse>> =
    MutableLiveData<Response<CreateTrackActivityResponse>>()

  fun callCreateTrackActivityApi(lastTrip : TripModel) {
    val completeValue = lastTrip.purpose
    val idx =completeValue.indexOf(':');
    val purpose = completeValue.substring(0 , idx-1)
    val descript = completeValue.substring(idx+2)
    viewModelScope.launch {
      progressLiveData.postValue(true)
      createTrackActivityLiveData.postValue(
        networkRepository.createTrackActivity(
          createTrackActivityRequest = CreateTrackActivityRequest(
            endDate = changeDateFormat(lastTrip.endTime),
            startLong = lastTrip.startLong,
            endLat = lastTrip.endLati,
            endLong = lastTrip.endLong,
            startLat = lastTrip.startLati,
            totalDistance = lastTrip.distance.toString(),
            purpose =purpose,
            description = descript,
            email = prefs.getEmail(),
            empId = prefs.getUserID(),
            startDate = changeDateFormat(lastTrip.startTime))
        )
      )
      progressLiveData.postValue(false)
    }
  }
  private fun changeDateFormat(startTime : String) : String{
    val dateFormat = SimpleDateFormat(
      "dd/MM/yyyy HH:mm:ss"
    )

    val dateFormat2 = SimpleDateFormat(
      "yyyy-MM-dd HH:mm:ss"
    )
    var startDate= dateFormat.parse(startTime)

    return dateFormat2.format(startDate)



  }
  fun bindCreateTrackActivityResponse(response: CreateTrackActivityResponse) {
    val tripStartedModelValue = tripStartedModel.value ?:TripStartedModel()
    prefs.setEndTripMessage(response.message)
    tripStartedModel.value = tripStartedModelValue
  }
  fun getLoggedInEmail() : String?{
    return prefs.getEmail()
  }
  fun getLoggedInEmpID() : String?{
    return prefs.getUserID()
  }
  fun getReplyMessage() : String?{
    return prefs.getEndTripMessage()
  }
}
