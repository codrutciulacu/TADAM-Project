package com.codrut.personal.finalprojecttadam

import com.codrut.personal.finalprojecttadam.data.local.TadamDatabase
import com.codrut.personal.finalprojecttadam.data.remote.RetrofitClient
import com.codrut.personal.finalprojecttadam.data.repository.DayPlanRepository
import com.codrut.personal.finalprojecttadam.data.repository.FamilyRepository
import com.codrut.personal.finalprojecttadam.data.repository.JournalRepository
import com.codrut.personal.finalprojecttadam.data.repository.MemoryBookRepository
import com.codrut.personal.finalprojecttadam.data.repository.UserRepository
import com.codrut.personal.finalprojecttadam.data.repository.WellnessRepository
import com.codrut.personal.finalprojecttadam.data.repository.http.*

object AppDependencies {
    private lateinit var db: TadamDatabase

    fun init(database: TadamDatabase) {
        db = database
    }

    val userRepo: UserRepository get() = HttpUserRepository(RetrofitClient.api, db.userDao())
    val dayPlanRepo: DayPlanRepository get() = HttpDayPlanRepository(RetrofitClient.api, db.dayPlanDao())
    val familyRepo: FamilyRepository get() = HttpFamilyRepository(RetrofitClient.api, db.familyDao())
    val memoryBookRepo: MemoryBookRepository get() = HttpMemoryBookRepository(RetrofitClient.api, db.albumDao())
    val journalRepo: JournalRepository get() = HttpJournalRepository(RetrofitClient.api, db.journalNoteDao())
    val wellnessRepo: WellnessRepository get() = HttpWellnessRepository(RetrofitClient.api, db.moodEntryDao())
}
