package com.example.dragonballapiandroid.data.repository

import com.example.dragonballapiandroid.data.model.Character
import com.example.dragonballapiandroid.data.remote.CharacterDataSource
import com.example.dragonballapiandroid.data.remote.CharacterRemoteDataSource
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val dataSource: CharacterDataSource
): CharacterRepository {
    override suspend fun readAll(): List<Character> {
        return dataSource.readAll()
    }

    override suspend fun readOne(id: Long): Character? {
        return dataSource.readOne(id)
    }

    override suspend fun readPage(page: Int): List<Character> {
        return dataSource.readPage(page)
    }

}
