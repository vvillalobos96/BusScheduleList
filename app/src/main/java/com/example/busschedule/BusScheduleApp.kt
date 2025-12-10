/*
Virginia Villalobos
This class kicks off the program & gets the database
 */
package com.example.busschedule

import android.app.Application
import androidx.room.Room
import com.example.busschedule.data.ScheduleDatabase
//added to manifest; wouldn't work otherwise
class BusScheduleApp: Application() {
    val database: ScheduleDatabase by lazy {
        ScheduleDatabase.getDatabase(this)
    }
}