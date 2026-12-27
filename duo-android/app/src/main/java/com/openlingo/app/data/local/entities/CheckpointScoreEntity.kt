package com.openlingo.app.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "checkpoint_scores",
    indices = [Index(value = ["userId", "courseId", "level"])],
)
data class CheckpointScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val courseId: Int,
    val level: String, // "A1", "A2", "B1", "N5", "N4"
    val correct: Int,
    val total: Int,
    val timestamp: Long = System.currentTimeMillis(),
)
