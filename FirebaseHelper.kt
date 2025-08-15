package com.soumitro.smartrepair

import com.google.firebase.database.FirebaseDatabase

object FirebaseHelper {
    val repairRef = FirebaseDatabase.getInstance().getReference("repair_logs")
    val cropRef = FirebaseDatabase.getInstance().getReference("crop_logs")
}