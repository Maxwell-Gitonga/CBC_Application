package com.example.cbc_point_deduction

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "teacher")
data class Teacher(
    @PrimaryKey(autoGenerate = true)
    val teacher_ID: Int = 0,
    val T_name: String,
    val T_department: String,
    val T_email: String,
    val password: String
)
