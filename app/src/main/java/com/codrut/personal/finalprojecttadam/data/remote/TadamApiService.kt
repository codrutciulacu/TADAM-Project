package com.codrut.personal.finalprojecttadam.data.remote

import retrofit2.http.*

interface TadamApiService {

    @GET("api/user")
    suspend fun getUser(): UserDto

    @GET("api/day-plan")
    suspend fun getDayPlan(): List<DayPlanItemDto>

    @POST("api/day-plan")
    suspend fun addDayPlanItem(@Body request: AddDayPlanItemRequest): DayPlanItemDto

    @DELETE("api/day-plan/{id}")
    suspend fun deleteDayPlanItem(@Path("id") id: String)

    @GET("api/family")
    suspend fun getFamilyMembers(): List<FamilyMemberDto>

    @GET("api/albums")
    suspend fun getAlbums(): List<AlbumDto>

    @GET("api/journal/notes")
    suspend fun getJournalNotes(): List<JournalNoteDto>

    @POST("api/journal/notes")
    suspend fun createJournalNote(@Body request: CreateNoteRequest): JournalNoteDto

    @DELETE("api/journal/notes/{id}")
    suspend fun deleteJournalNote(@Path("id") id: String)

    @GET("api/wellness/mood/today")
    suspend fun getTodayMood(): MoodEntryDto?

    @POST("api/wellness/mood")
    suspend fun saveMood(@Body request: SaveMoodRequest): MoodEntryDto
}
