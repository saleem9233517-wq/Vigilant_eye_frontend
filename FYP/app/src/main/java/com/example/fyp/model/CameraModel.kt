package com.example.fyp.model

//data class CameraModel(
//val id: Int,
//val name: String,
//val location: String,
//val isActive: Boolean,
//val status: String,
//val ipAddress: String?,
//val active_time: String?
//
//
//)

data class CameraModel(
    val cameras: String,
    val id: Int,
    val location: String,
    val rtsp_url: String,
    val placeno: String,
    var name: String,
    val ipAddress: String,
    val status: String,
    val location_id: Int,
    val camera_name: String,
    val active_time: String,
    val image_url: String,
    val time: String?,
    val camera_id: Int

)


