package com.example.cbc_point_deduction

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    tableName = "parent_student",
    primaryKeys = ["parent_ID", "student_ID"],
    foreignKeys = [
        ForeignKey(entity = Parent::class, parentColumns = ["parent_ID"], childColumns = ["parent_ID"], onDelete = ForeignKey.CASCADE),
        ForeignKey(
            entity = Student::class,
            parentColumns = ["student_ID"],
            childColumns = ["student_ID"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class ParentStudentCrossRef(
    val parent_ID: Int,
    val student_ID: Int
)
