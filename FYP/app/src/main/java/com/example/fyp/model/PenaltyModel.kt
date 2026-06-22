package com.example.fyp.model

import com.google.gson.annotations.SerializedName

data class PenaltyModel(
    val student_name: String?,
    val PenaltyID: Int?,
    val penalty_message: String?,
    @SerializedName("Status")
    val status: String?,
    val activity: String?,
    val detection_date: String?,
    val location: String?,
    val date: String?,
    val time: String?,
    val userId: Int?,
    val penalty_id: Int,

    val detection_id: Int,
    val regno: String,
    val section: String

)

