package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private lateinit var dot1: View
    private lateinit var dot2: View
    private lateinit var dot3: View

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        dot1 = findViewById(R.id.dot1)
        dot2 = findViewById(R.id.dot2)
        dot3 = findViewById(R.id.dot3)

        startDotAnimation()
        goToNextScreen()
    }

    private fun startDotAnimation() {

        handler.postDelayed({ setDot(1) }, 0)
        handler.postDelayed({ setDot(2) }, 600)
        handler.postDelayed({ setDot(3) }, 1200)

        // loop animation feel (optional smooth effect)
        handler.postDelayed({ startDotAnimation() }, 1800)
    }

    private fun goToNextScreen() {
        handler.postDelayed({
            startActivity(Intent(this, OnboardingActivity::class.java))
            finish()
        }, 3000)
    }

    private fun setDot(active: Int) {

        dot1.setBackgroundResource(R.drawable.dot_unselected)
        dot2.setBackgroundResource(R.drawable.dot_unselected)
        dot3.setBackgroundResource(R.drawable.dot_unselected)

        when (active) {
            1 -> dot1.setBackgroundResource(R.drawable.dot_selected)
            2 -> dot2.setBackgroundResource(R.drawable.dot_selected)
            3 -> dot3.setBackgroundResource(R.drawable.dot_selected)
        }
    }
}