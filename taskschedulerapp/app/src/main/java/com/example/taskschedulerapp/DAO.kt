package com.example.taskschedulerapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query


@Dao
interface ProfileDao{

    @Insert
    suspend fun setProfile(account: Account)
    @Delete
    suspend fun deleteProfile(account: Account)



}