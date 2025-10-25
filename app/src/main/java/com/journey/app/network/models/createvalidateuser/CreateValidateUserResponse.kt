package com.journey.app.network.models.createvalidateuser

import com.google.gson.annotations.SerializedName

data class CreateValidateUserResponse(

	@field:SerializedName("data")
	val data: CreateValidateUserResponseData? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null
)

data class CreateValidateUserResponseData(

	@field:SerializedName("emp_code")
	val empCode: String? = null,

	@field:SerializedName("user_id")
	val userId: String? = null,

	@field:SerializedName("email")
	val email: String? = null
)
