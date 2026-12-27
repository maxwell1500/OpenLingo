package com.openlingo.app.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "lessons",
    indices = [Index(value = ["unitId"])],
)
data class LessonEntity(
    @PrimaryKey val id: Int,
    val unitId: Int,
    val title: String,
    val orderIndex: Int,
    val lastSynced: Long = System.currentTimeMillis(),
)
