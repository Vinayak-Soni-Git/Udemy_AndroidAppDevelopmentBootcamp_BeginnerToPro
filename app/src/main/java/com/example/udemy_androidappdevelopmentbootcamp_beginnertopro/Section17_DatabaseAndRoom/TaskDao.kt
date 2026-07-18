package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom.models.Task

@Dao
interface TaskDao{
    @Insert
    fun createTask(task: Task)

    @Query("SELECT * from task")
    fun getAllTasks():List<Task>

    @Update
    fun updateTask(task: Task)

    @Delete
    fun deleteTask(task: Task)
}