package com.example.cbc_point_deduction

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Student::class, Parent::class, Teacher::class, Admin::class,
        ConductRecord::class, Ruleset::class, ParentStudentCrossRef::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CbcDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun conductDao(): ConductDao

    companion object {
        @Volatile
        private var INSTANCE: CbcDatabase? = null

        fun getDatabase(context: Context): CbcDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CbcDatabase::class.java,
                    "cbc_database"
                )
                    .fallbackToDestructiveMigration() // CAUTION: Wipes DB on upgrade!
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
