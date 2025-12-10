/*
Virginia Villalobos
This class defines the queries for this project
 */
package com.example.busschedule.data
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ScheduleDAO {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(schedule: BusSchedule)

    @Update
    suspend fun update(schedule: BusSchedule)

    @Delete
    suspend fun delete(schedule: BusSchedule)

    @Query("SELECT * from schedule WHERE stop_name = :stopName")
    fun getTime(stopName: String): Flow<List<BusSchedule>>

    @Query("SELECT * from schedule ORDER BY arrival_time ASC")
    fun getAll(): Flow<List<BusSchedule>>

    //nothing showing, count for debug
    @Query("SELECT COUNT(*) FROM schedule")
    suspend fun countAll(): Int

}