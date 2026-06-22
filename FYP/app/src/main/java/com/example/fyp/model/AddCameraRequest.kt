package com.example.fyp.model

data class AddCameraRequest(
    val camera_name: String,
    val ipAddress: String,
    val status: String,
    val direction: String
)