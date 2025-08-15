package com.soumitro.smartrepair

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.soumitro.smartrepair.databinding.ActivityRepairLogBinding
import com.google.firebase.database.FirebaseDatabase

class RepairLogActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRepairLogBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRepairLogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val model = binding.etPhoneModel.text.toString()
            val issue = binding.etIssue.text.toString()
            val temp = binding.etTemperature.text.toString()

            val log = mapOf("model" to model, "issue" to issue, "temperature" to temp)
            FirebaseDatabase.getInstance().getReference("repair_logs").push().setValue(log)
        }
    }
}