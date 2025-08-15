package com.soumitro.smartrepair

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.soumitro.smartrepair.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRepairLog.setOnClickListener {
            startActivity(Intent(this, RepairLogActivity::class.java))
        }

        binding.btnCropTracker.setOnClickListener {
            startActivity(Intent(this, CropTrackerActivity::class.java))
        }
    }
}