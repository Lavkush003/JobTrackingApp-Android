package com.example.jobtrackingapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.jobtrackingapp.data.local.dao.ApplicationDao
import com.example.jobtrackingapp.data.local.dao.JobDao
import com.example.jobtrackingapp.data.local.dao.StatusHistoryDao
import com.example.jobtrackingapp.data.local.dao.UserDao
import com.example.jobtrackingapp.data.local.entity.Application
import com.example.jobtrackingapp.data.local.entity.Job
import com.example.jobtrackingapp.data.local.entity.StatusHistory
import com.example.jobtrackingapp.data.local.entity.User

@Database(
    entities = [User::class, Job::class, Application::class, StatusHistory::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun jobDao(): JobDao
    abstract fun applicationDao(): ApplicationDao
    abstract fun statusHistoryDao(): StatusHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "job_tracking_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
