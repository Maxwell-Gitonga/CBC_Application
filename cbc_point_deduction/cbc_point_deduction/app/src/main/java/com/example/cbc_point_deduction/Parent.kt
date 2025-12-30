package com.example.cbc_point_deduction

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "parent")
data class Parent(
    @PrimaryKey(autoGenerate = true)
    val parent_ID: Int = 0,
    val P_name: String,
    val P_email: String,
    val password: String
)
