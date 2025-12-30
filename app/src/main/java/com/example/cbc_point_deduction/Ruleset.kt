package com.example.cbc_point_deduction

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ruleset")
data class Ruleset(
    @PrimaryKey(autoGenerate = true)
    val rule_ID: Int = 0,
    val R_name: String,
    val R_description: String,
    val R_points: Int
)
