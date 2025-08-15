package com.soumitro.smartrepair

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.soumitro.smartrepair.databinding.ActivityCropTrackerBinding
import com.google.firebase.database.FirebaseDatabase

class CropTrackerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCropTrackerBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCropTrackerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSaveCrop.setOnClickListener {
            val crop = binding.etCropName.text.toString()
            val sprayDate = binding.etSprayDate.text.toString()
            val disease = binding.etDisease.text.toString()

            val log = mapOf("crop" to crop, "spray_date" to sprayDate, "disease" to disease)
            FirebaseDatabase.getInstance().getReference("crop_logs").push().setValue(log)
        }
    }
}