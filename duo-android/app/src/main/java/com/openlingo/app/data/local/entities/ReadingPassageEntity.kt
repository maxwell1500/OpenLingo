package com.openlingo.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A graded reading passage attached to a curriculum unit. A STORY challenge
 * which carries `passageId` renders this text above its comprehension question,
 * instead of embedding the passage in the challenge's question string.
 */
@Entity(tableName = "reading_passages")
data class ReadingPassageEntity(
    @PrimaryKey val id: Int,
    val unitId: Int,
    val lessonId: Int? = null,
    val title: String,
    val body: String,
    val audioSrc: String? = null,
    val orderIndex: Int = 0,
    val lastSynced: Long = System.currentTimeMillis(),
)
