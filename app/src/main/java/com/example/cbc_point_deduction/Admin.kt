package com.example.cbc_point_deduction

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "admin")
data class Admin(
    @PrimaryKey(autoGenerate = true)
    val admin_ID: Int = 0,
    val A_name: String,
    val A_email: String,
    val password: String,
    val role: String
)