package com.example.dragonballapiandroid.data.local


import com.example.dragonballapiandroid.data.remote.CharacterDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import javax.inject.Inject

class CharacterLocalDataSource @Inject constructor(
    private val scope : CoroutineScope,
    private val characterDao: CharacterDao
): CharacterDataSource {
    override suspend fun addAll(characterList: List<Character>){
        characterList.forEach {
            character ->
                val entity = character.toEntity()
            withContext(Dispatchers.IO){
                CharacterDao.insert(entity)
            }

        }
    }

    override suspend fun readAll(): List<com.example.dragonballapiandroid.data.model.Character> {
        TODO("Not yet implemented")
    }

    override suspend fun readOne(id: Long): com.example.dragonballapiandroid.data.model.Character? {
        TODO("Not yet implemented")
    }

    override suspend fun readPage(page: Int): List<com.example.dragonballapiandroid.data.model.Character> {
        TODO("Not yet implemented")
    }
}