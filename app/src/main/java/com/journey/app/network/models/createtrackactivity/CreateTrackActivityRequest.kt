package com.journey.app.network.models.createtrackactivity

import com.google.gson.annotations.SerializedName

data class CreateTrackActivityRequest(

	@field:SerializedName("end_date")
	val endDate: String? = null,

	@field:SerializedName("start_long")
	val startLong: String? = null,

	@field:SerializedName("end_lat")
	val endLat: String? = null,

	@field:SerializedName("end_long")
	val endLong: String? = null,

	@field:SerializedName("start_lat")
	val startLat: String? = null,

	@field:SerializedName("total_distance")
	val totalDistance: String? = null,

	@field:SerializedName("description")
	val description: String? = null,

	@field:SerializedName("purpose")
	val purpose: String? = null,

	@field:SerializedName("email")
	val email: String? = null,

	@field:SerializedName("emp_id")
	val empId: String? = null,

	@field:SerializedName("start_date")
	val startDate: String? = null
)
