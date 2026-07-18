package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom.models.Task

@Database(entities = [Task::class], version = 1)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun getTaskDao(): TaskDao

    companion object {
        fun createDatabase(context: Context): TaskDatabase {
            return Room.databaseBuilder(context, TaskDatabase::class.java, "task_database").build()
        }
    }
}

