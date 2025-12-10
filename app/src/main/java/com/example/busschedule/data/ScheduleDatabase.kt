/*
Virginia Villalobos
This class allows the project to connect with/build the database
 */
package com.example.busschedule.data
import androidx.room.Database
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Room
@Database(entities = [BusSchedule::class], version = 2, exportSchema = false)
abstract class ScheduleDatabase : RoomDatabase() { //version 2 should help reset for database issues
    abstract fun scheduleDao(): ScheduleDAO
    companion object{
        @Volatile
        private var Instance: ScheduleDatabase? = null
        fun getDatabase(context: Context): ScheduleDatabase{
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, ScheduleDatabase::class.java, "busschedule")
                    .createFromAsset("database/bus_schedule.db")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}