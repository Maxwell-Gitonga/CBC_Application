package com.example.cbc_point_deduction

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class ParentWithStudents(
    @Embedded val parent: Parent,
    @Relation(
        parentColumn = "parent_ID",
        entityColumn = "student_ID",
        associateBy = Junction(ParentStudentCrossRef::class)
    )
    val students: List<Student>
)
