package com.journey.app.appcomponents.utility

import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import com.journey.app.R
import com.journey.app.appcomponents.di.MyApp
import kotlin.String
import kotlin.Unit

class PreferenceHelper {
  private val masterKeyAlias: String = createGetMasterKey()


  private val sharedPreference: SharedPreferences = EncryptedSharedPreferences.create(
  MyApp.getInstance().resources.getString(R.string.app_name),
  masterKeyAlias,
  MyApp.getInstance().applicationContext,
  EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
  EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
  )


  /**
   * Creates or gets the master key provided,
   * The encryption scheme is required fields to ensure that the type of encryption used is clear to
   * developers.
   *
   * @return the string value of encrypted key
   */
  private fun createGetMasterKey(): String = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)

  fun setStatus(paramValue: String?): Unit {
    with(sharedPreference.edit()) {
      this.putString("Status", paramValue!!)
      apply()
    }
  }

  fun getStatus(): String? = sharedPreference.getString("Status", null)

  fun setEmail(paramValue: String?): Unit {
    with(sharedPreference.edit()) {
      this.putString("Email", paramValue!!)
      apply()
    }
  }

  fun getEmail(): String? = sharedPreference.getString("Email", null)

  fun setEMPCODE(paramValue: String?): Unit {
    with(sharedPreference.edit()) {
      this.putString("EMP_CODE", paramValue!!)
      apply()
    }
  }

  fun getEMPCODE(): String? = sharedPreference.getString("EMP_CODE", null)

  fun setEndTripMessage(paramValue: String?): Unit {
    with(sharedPreference.edit()) {
      this.putString("EndTripMessage", paramValue!!)
      apply()
    }
  }

  fun getEndTripMessage(): String? = sharedPreference.getString("EndTripMessage", null)

  fun setUserID(paramValue: String?) {
    with(sharedPreference.edit()) {
      this.putString("User_ID", paramValue!!)
      apply()
    }
  }

  fun getUserID(): String? = sharedPreference.getString("User_ID", null)
}
