package com.example.cbc_point_deduction

// Minimal repository example. Replace with real Room queries / password hashing etc.

class CbcRepository(
    private val userDao: UserDao,
    private val conductDao: ConductDao
) {

    /**
     * Minimal loginStudent: try to find the student by ID and compare stored password.
     * Replace with secure password hashing (BCrypt) and proper queries.
     */
    fun loginStudent(studentId: String, plainPassword: String): Student? {
        // userDao.getStudentById should be implemented in UserDao; return null if not found.
        val student = userDao.getStudentById(studentId) ?: return null

        // For now, assume Student.password contains the stored plain/hashed password.
        // Replace with real hash verification:
        return if (verifyPassword(plainPassword, student.password)) student else null
    }

    private fun verifyPassword(password: String, stored: String): Boolean {
        // TODO: replace with BCrypt; this is placeholder (insecure)
        return password == stored || ("hashed_$password" == stored)
    }
}
