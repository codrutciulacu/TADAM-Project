package com.codrut.personal.finalprojecttadam

import android.app.Application
import androidx.room.Room
import com.codrut.personal.finalprojecttadam.data.local.TadamDatabase

class TadamApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val db = Room.databaseBuilder(this, TadamDatabase::class.java, "tadam.db").build()
        AppDependencies.init(db)
    }
}
