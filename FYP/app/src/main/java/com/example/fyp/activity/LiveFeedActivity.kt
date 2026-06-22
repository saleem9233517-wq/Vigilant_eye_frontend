package com.example.fyp.activity

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.fyp.R

class LiveFeedActivity : AppCompatActivity() {

    lateinit var imgFeed: ImageView
    lateinit var txtCameraName: TextView
    lateinit var txtStatus: TextView
    lateinit var txtTime: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_live_feed)

        imgFeed = findViewById(R.id.imgFeed)
        txtCameraName = findViewById(R.id.txtCameraName)
        txtStatus = findViewById(R.id.txtStatus)
        txtTime = findViewById(R.id.txtTime)

        // ✅ Receive ALL dynamic data from adapter
        val name = intent.getStringExtra("camera_name") ?: "Unknown"
        val location = intent.getStringExtra("camera_location") ?: "Unknown"
        val imageUrl = intent.getStringExtra("camera_image")
        val status = intent.getStringExtra("camera_status") ?: "UNKNOWN"
        val time = intent.getStringExtra("camera_time") ?: "--:--"

        // ✅ SET DATA
        txtCameraName.text = "$name - $location"
        txtStatus.text = status
        txtTime.text = time

        // ✅ IMAGE / STREAM
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_camera_placeholder)
            .error(R.drawable.ic_camera_error)
            .into(imgFeed)
    }
}