package com.example.fyp.activity

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.MediaController
import android.widget.ProgressBar
import android.widget.Toast
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.example.fyp.R

class VideoPlayerActivity : AppCompatActivity() {

    private lateinit var videoView: VideoView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_player)

        videoView = findViewById(R.id.videoView)
        progressBar = findViewById(R.id.progressBar)

        val videoUrl = intent.getStringExtra("video_url")

        if (videoUrl.isNullOrEmpty()) {
            Toast.makeText(this, "No video URL provided", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupPlayer(videoUrl)
    }

    private fun setupPlayer(url: String) {
        progressBar.visibility = View.VISIBLE

        val uri = Uri.parse(url)
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)

        videoView.setMediaController(mediaController)
        videoView.setVideoURI(uri)

        // When ready
        videoView.setOnPreparedListener { mp ->
            progressBar.visibility = View.GONE
            mp.isLooping = true
            videoView.start()
        }

        // Handle errors
        videoView.setOnErrorListener { _, what, extra ->
            progressBar.visibility = View.GONE
            Toast.makeText(
                this,
                "Error playing video (what=$what, extra=$extra)",
                Toast.LENGTH_LONG
            ).show()
            true
        }

        // Optional: show loader while buffering again
        videoView.setOnInfoListener { _, what, _ ->
            if (what == android.media.MediaPlayer.MEDIA_INFO_BUFFERING_START) {
                progressBar.visibility = View.VISIBLE
            } else if (what == android.media.MediaPlayer.MEDIA_INFO_BUFFERING_END) {
                progressBar.visibility = View.GONE
            }
            false
        }
    }

    override fun onPause() {
        super.onPause()
        if (videoView.isPlaying) videoView.pause()
    }

    override fun onResume() {
        super.onResume()
        videoView.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        videoView.stopPlayback()
    }
}