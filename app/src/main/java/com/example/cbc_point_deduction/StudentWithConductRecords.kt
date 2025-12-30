package com.example.cbc_point_deduction

import androidx.room.Embedded
import androidx.room.Relation

data class StudentWithConductRecords(
    @Embedded val student: Student,
    @Relation(
        parentColumn = "student_ID",
        entityColumn = "student_ID"
    )
    val conductRecords: List<ConductRecord>
)
