package com.example.personalmanager.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "tasks",
    indices = [
        Index(value = ["dueTime"]),
        Index(value = ["contextType"]),
        Index(value = ["isDone"])
    ]
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val contextType: String,
    val dueTime: Long,
    val remindBeforeMin: Int = 15,
    val isDone: Boolean = false
)