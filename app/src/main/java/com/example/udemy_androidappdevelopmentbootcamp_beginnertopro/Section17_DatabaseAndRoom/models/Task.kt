package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Task(
    @PrimaryKey(autoGenerate = true) val taskId:Int = 0,
    val title:String,
    val description:String? = null,
    val isStarted:Boolean? = false
)