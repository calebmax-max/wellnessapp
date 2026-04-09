package com.example.wellnessapp

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<ImageView>(R.id.logoImage)
        val title = findViewById<TextView>(R.id.tvWelcome)
        val subtitle = findViewById<TextView>(R.id.tvSubtitle)

        // Fade + Slide animations from XML anim files
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)

        logo.startAnimation(fadeIn)
        title.startAnimation(slideUp)
        subtitle.startAnimation(fadeIn)

        // Pulse animation for logo
        val scaleX = ObjectAnimator.ofFloat(logo, "scaleX", 1f, 1.15f, 1f)
        scaleX.duration = 1200
        scaleX.repeatCount = ObjectAnimator.INFINITE
        scaleX.interpolator = AccelerateDecelerateInterpolator()
        scaleX.start()

        val scaleY = ObjectAnimator.ofFloat(logo, "scaleY", 1f, 1.15f, 1f)
        scaleY.duration = 1200
        scaleY.repeatCount = ObjectAnimator.INFINITE
        scaleY.interpolator = AccelerateDecelerateInterpolator()
        scaleY.start()

        // Move to MainActivity after 4 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 4000)
    }
}