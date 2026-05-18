package com.example.matrusneh.data.repository

import com.example.matrusneh.data.local.dao.UserProfileDao
import com.example.matrusneh.data.local.entity.UserProfileEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepository @Inject constructor(
    private val userProfileDao: UserProfileDao,
) {
    fun observeProfile(): Flow<UserProfileEntity?> = userProfileDao.observeProfile()

    suspend fun saveProfile(name: String, lmpMillis: Long?) {
        userProfileDao.upsert(
            UserProfileEntity(
                id = 1,
                displayName = name,
                lmpDateMillis = lmpMillis,
            ),
        )
    }
}
