/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.busschedule.ui
/*
Virginia Villalobos
This class defines the flow lists that get fed into BusScheduleScreens.kt
 */
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.busschedule.data.BusSchedule
import com.example.busschedule.data.ScheduleDAO
import kotlinx.coroutines.flow.Flow
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import com.example.busschedule.BusScheduleApp
import kotlinx.coroutines.launch

class BusScheduleViewModel(private val scheduleDao: ScheduleDAO): ViewModel() {

    //nothing showing, count to logcat for debug
    init {
        viewModelScope.launch {
            val count = scheduleDao.countAll()
            android.util.Log.d("CheckRows", "Rows in schedule table: $count")
        }
    }

    // Get example bus schedule
    fun getFullSchedule(): Flow<List<BusSchedule>> = scheduleDao.getAll()
        /*flowOf(
        listOf(
            BusSchedule(
                1,
                "Example Street",
                0
            )
        )
    )*/

    // Get example bus schedule by stop
    fun getScheduleFor(stopName: String): Flow<List<BusSchedule>> = scheduleDao.getTime(stopName)
        /*flowOf(
        listOf(
            BusSchedule(
                1,
                "Example Street",
                0
            )
        )
    )*/



    companion object {
        val factory : ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as BusScheduleApp)
                BusScheduleViewModel(application.database.scheduleDao())
            }
        }
    }
}
