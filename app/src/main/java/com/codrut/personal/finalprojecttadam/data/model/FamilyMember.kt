package com.codrut.personal.finalprojecttadam.data.model

data class FamilyMember(
    val id: String,
    val name: String,
    val relation: String,
    val emoji: String,
    val phoneNumber: String = "",
    val color: ColorToken,
)
