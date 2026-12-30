package com.example.lab.data

import com.example.lab.data.local.AdventureDao
import com.example.lab.model.Adventure
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AdventureRepository(
    private var adventureDao: AdventureDao
) {
    fun observeAdventures(): Flow<List<Adventure>> =
        adventureDao
            .getAll()
            .map { entities ->

                entities.map {
                    it.toAdventure()
                }
            }

    suspend fun addAdventure(
        adventure: Adventure
    ) {
        adventureDao.insert(
            adventure.toEntity()
        )
    }

    suspend fun updateAdventure(
        adventure: Adventure
    ) {
        adventureDao.update(
            adventure.toEntity()
        )
    }

    suspend fun deleteAdventure(
        adventure: Adventure
    ) {
        adventureDao.delete(
            adventure.toEntity()
        )
    }
}