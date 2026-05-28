package com.codrut.personal.finalprojecttadam.data.repository

import com.codrut.personal.finalprojecttadam.data.model.FamilyMember
import kotlinx.coroutines.flow.Flow

interface FamilyRepository {
    fun getFamilyMembers(): Flow<List<FamilyMember>>
}
