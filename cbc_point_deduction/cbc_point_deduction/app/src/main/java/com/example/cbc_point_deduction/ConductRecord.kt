package com.example.cbc_point_deduction

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "conduct_record",
    foreignKeys = [
        ForeignKey(
            entity = Student::class,
            parentColumns = ["student_ID"],
            childColumns = ["student_ID"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Teacher::class,
            parentColumns = ["teacher_ID"],
            childColumns = ["teacher_ID"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Ruleset::class,
            parentColumns = ["rule_ID"],
            childColumns = ["rule_ID"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    // Add indices for better query performance on foreign keys
    indices = [
        Index("student_ID"),
        Index("teacher_ID"),
        Index("rule_ID")
    ]
)
data class ConductRecord(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "conduct_ID")
    val conductId: Int = 0,

    // Use camelCase for property names
    @ColumnInfo(name = "student_ID")
    val studentId: Int,

    @ColumnInfo(name = "teacher_ID")
    val teacherId: Int?,

    @ColumnInfo(name = "rule_ID")
    val ruleId: Int?,

    val offenceDate: String, // Stored as "YYYY-MM-DD"

    val offenceDescription: String, // Corrected from "OffenceDescription"

    val pointsDeducted: Int
)
