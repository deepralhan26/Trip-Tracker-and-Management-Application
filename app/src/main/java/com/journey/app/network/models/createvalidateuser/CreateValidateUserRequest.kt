package com.journey.app.network.models.createvalidateuser

import com.google.gson.annotations.SerializedName

data class CreateValidateUserRequest(

	@field:SerializedName("password")
	val password: String? = null,

	@field:SerializedName("email")
	val email: String? = null
)
