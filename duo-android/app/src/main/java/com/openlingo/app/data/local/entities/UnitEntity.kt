package com.openlingo.app.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "units",
    indices = [Index(value = ["courseId"])],
)
data class UnitEntity(
    @PrimaryKey val id: Int,
    val courseId: Int,
    val title: String,
    val description: String,
    val orderIndex: Int,
    val lastSynced: Long = System.currentTimeMillis(),
)
