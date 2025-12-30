package com.example.cbc_point_deduction

import android.app.Application

class CbcApplication : Application() {

    // singletons for DB and repository
    val database: CbcDatabase by lazy {
        CbcDatabase.getDatabase(this)
    }

    val repository: CbcRepository by lazy {
        CbcRepository(database.userDao(), database.conductDao())
    }
}
