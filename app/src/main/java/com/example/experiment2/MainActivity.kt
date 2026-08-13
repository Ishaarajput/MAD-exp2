package com.example.experiment2

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)

        Log.d("LIFECYCLE", "onCreate() called")
        statusText.text = "onCreate() called"
    }

    override fun onStart() {
        super.onStart()

        Log.d("LIFECYCLE", "onStart() called")
        statusText.text = "onStart() called"
    }

    override fun onResume() {
        super.onResume()

        Log.d("LIFECYCLE", "onResume() called")
        statusText.text = "onResume() called"
    }

    override fun onPause() {
        super.onPause()

        Log.d("LIFECYCLE", "onPause() called")
        Log.d("LIFECYCLE", "Activity is paused")
    }

    override fun onStop() {
        super.onStop()

        Log.d("LIFECYCLE", "onStop() called")
    }

    override fun onDestroy() {
        super.onDestroy()

        Log.d("LIFECYCLE", "onDestroy() called")
    }
}