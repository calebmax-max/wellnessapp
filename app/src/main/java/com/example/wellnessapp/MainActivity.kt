package com.example.wellnessapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {




    private var mInterstitialAd: InterstitialAd? = null
    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets



        }

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this) { initializationStatus ->
            Log.d(TAG, "Ads Initialization Complete")
            loadBannerAd()
            loadInterstitialAd()
        }

        setupButtons()
    }

    private fun loadBannerAd() {
        val adView = findViewById<AdView>(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        
        adView.adListener = object : AdListener() {
            override fun onAdLoaded() {
                Log.d(TAG, "Banner Ad Loaded")
            }

            override fun onAdFailedToLoad(adError: LoadAdError) {
                Log.e(TAG, "Banner Ad Failed to Load: ${adError.message}")
            }
        }
        
        adView.loadAd(adRequest)
    }

    private fun setupButtons() {
        val healthButton = findViewById<Button>(R.id.health_recipes)
        val nutritionButton = findViewById<Button>(R.id.nutrition_advice)
        val meditationButton = findViewById<Button>(R.id.meditation)
        val hydrationButton = findViewById<Button>(R.id.hydration_alert)
        val exerciseButton = findViewById<Button>(R.id.start_exercise)
        val motivationButton = findViewById<Button>(R.id.daily_motivation)
        val weeklyGoalsButton = findViewById<Button>(R.id.weekly_goals)
        val progressButton = findViewById<Button>(R.id.check_progress)
        val learnMoreButton = findViewById<Button>(R.id.learnmore)

        healthButton.setOnClickListener {
            showInterstitialAd {
                startActivity(Intent(this, HealthActivity::class.java))
            }
        }

        nutritionButton.setOnClickListener {
            startActivity(Intent(this, NutritionActivity::class.java))
        }

        meditationButton.setOnClickListener {
            startActivity(Intent(this, MeditationActivity::class.java))
        }

        hydrationButton.setOnClickListener {
            showInterstitialAd {
                startActivity(Intent(this, HydrationActivity::class.java))
            }
        }

        exerciseButton.setOnClickListener {
            startActivity(Intent(this, ExerciseActivity::class.java))
        }

        motivationButton.setOnClickListener {
            startActivity(Intent(this, MotivationActivity::class.java))
        }

        weeklyGoalsButton.setOnClickListener {
            startActivity(Intent(this, WeeklyGoalsActivity::class.java))
        }

        progressButton.setOnClickListener {
            startActivity(Intent(this, ProgressActivity::class.java))
        }

        learnMoreButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.healthline.com/"))
            startActivity(intent)
        }
    }

    private fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // Test ID
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                    Log.d(TAG, "Interstitial Ad Loaded")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                    Log.e(TAG, "Interstitial Ad Failed to Load: ${error.message}")
                }
            }
        )
    }

    private fun showInterstitialAd(onAdDismissed: () -> Unit) {
        if (mInterstitialAd != null) {
            mInterstitialAd?.fullScreenContentCallback = object : com.google.android.gms.ads.FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    mInterstitialAd = null
                    loadInterstitialAd() // Load the next one
                    onAdDismissed()
                }

                override fun onAdFailedToShowFullScreenContent(adError: com.google.android.gms.ads.AdError) {
                    mInterstitialAd = null
                    onAdDismissed()
                }
            }
            mInterstitialAd?.show(this)
        } else {
            onAdDismissed()
        }
    }
}