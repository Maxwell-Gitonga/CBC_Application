package com.example.cbc_point_deduction

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM student WHERE student_ID = :studentId")
    suspend fun getStudent(studentId: Int): Student

    @Query("SELECT * FROM student WHERE student_ID = :id AND password = :password")
    suspend fun loginStudent(id: Int, password: String): Student?

    @Query("SELECT * FROM parent WHERE P_email = :email AND password = :password")
    suspend fun loginParent(email: String, password: String): Parent?

    @Query("SELECT * FROM teacher WHERE teacher_ID = :id AND password = :password")
    suspend fun loginTeacher(id: Int, password: String): Teacher?

    @Query("SELECT * FROM admin WHERE admin_ID = :id")
    suspend fun getAdmin(id: Int): Admin?

    @Insert
    suspend fun registerStudent(student: Student)

    @Insert
    suspend fun registerParent(parent: Parent)

    @Query("SELECT * FROM student")
    fun getAllStudents(): Flow<List<Student>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun linkParentToStudent(crossRef: ParentStudentCrossRef)

    @Transaction
    @Query("SELECT * FROM parent WHERE parent_ID = :parentId")
    suspend fun getParentWithStudents(parentId: Int): ParentWithStudents
}
