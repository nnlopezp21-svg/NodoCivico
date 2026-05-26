package com.example.nodocivico.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class Report(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val category: String,

    val description: String,

    val location: String,

    val priority: Int,

    val status: String,

    val date: Long = System.currentTimeMillis()
)