package com.example.fyp.model

import com.google.gson.annotations.SerializedName

data class DetectionItem(

    @SerializedName("detection_id")
    val detectionId: Int?,

    @SerializedName("detected_activity")
    val detectedActivity: String?,

    @SerializedName("location")
    val location: String?,

    @SerializedName("date")
    val date: String?,

    @SerializedName("time")
    val time: String?,

    @SerializedName("accuracy")
    val accuracy: Double?,

    @SerializedName("video_path")
    val videoPath: String?,

    @SerializedName("students")
    var students: List<Student>?,

    var isSelected: Boolean = false
)

data class Student(

    @SerializedName("student_name")
    val studentName: String?,

    @SerializedName("registration_number")
    val registrationNumber: String?,

    @SerializedName("section")
    val section: String?,

    @SerializedName("semester")
    val semester: String?   // ✅ FIX
)