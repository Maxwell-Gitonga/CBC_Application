package com.example.cbc_point_deduction

import Student
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ConductDao {
    @Insert
    suspend fun insertConductRecord(record: ConductRecord)


    // Add this query if it doesn't already exist here
    @Query("SELECT * FROM student WHERE student_ID = :studentId")
    suspend fun getStudent(studentId: Int): Student?
    @Query("UPDATE student SET S_score = :newScore WHERE student_ID = :studentId")
    suspend fun updateStudentScore(studentId: Int, newScore: Int)

    @Query("SELECT * FROM ruleset WHERE rule_ID = :ruleId")
    suspend fun getRule(ruleId: Int): Ruleset? // Return nullable for safety

    /**
     * This method combines the insert and update operations into a single atomic transaction.
     * Room will automatically implement the body to ensure both succeed or neither do.
     */
    @Transaction
    suspend fun insertRecordAndUpdateScore(record: ConductRecord, newScore: Int) {
        insertConductRecord(record)
        // Use record.studentId which refers to the 'student_ID' column
        updateStudentScore(record.studentId, newScore)
    }

    // --- Other DAO methods ---
    @Query("SELECT * FROM ruleset")
    fun getAllRules(): Flow<List<Ruleset>>

    @Transaction
    @Query("SELECT * FROM student WHERE student_ID = :id")
    suspend fun getStudentWithConductRecords(id: Int): StudentWithConductRecords?
}
