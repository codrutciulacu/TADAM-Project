package com.codrut.personal.finalprojecttadam.data.model

data class JournalNote(
    val id: String,
    val timestampMs: Long,
    val body: String,
    val audioPath: String? = null,
    val color: ColorToken,
)
