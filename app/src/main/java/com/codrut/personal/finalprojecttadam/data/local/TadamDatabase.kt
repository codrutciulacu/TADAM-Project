package com.codrut.personal.finalprojecttadam.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.codrut.personal.finalprojecttadam.data.local.dao.*
import com.codrut.personal.finalprojecttadam.data.local.entity.*

@Database(
    entities = [
        UserEntity::class,
        DayPlanItemEntity::class,
        FamilyMemberEntity::class,
        AlbumEntity::class,
        JournalNoteEntity::class,
        MoodEntryEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class TadamDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun dayPlanDao(): DayPlanDao
    abstract fun familyDao(): FamilyDao
    abstract fun albumDao(): AlbumDao
    abstract fun journalNoteDao(): JournalNoteDao
    abstract fun moodEntryDao(): MoodEntryDao
}
