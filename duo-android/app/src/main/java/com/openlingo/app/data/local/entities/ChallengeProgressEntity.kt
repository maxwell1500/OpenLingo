package com.openlingo.app.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "challenge_progress", indices = [Index(value = ["userId", "challengeId"], unique = true)])
data class ChallengeProgressEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val challengeId: Int,
    val completed: Boolean,
    val synced: Boolean = false, // false for local offline progress
    val lastSynced: Long = System.currentTimeMillis(),
)
