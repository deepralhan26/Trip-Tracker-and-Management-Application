package com.journey.app.network.models.createtrackactivity

import com.google.gson.annotations.SerializedName

data class CreateTrackActivityResponse(

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null
)
