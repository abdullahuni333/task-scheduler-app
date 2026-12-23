package com.example.taskschedulerapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface ProfileDao{

    @Insert
    suspend fun setProfile(account: Account)
    @Delete
    suspend fun deleteProfile(account: Account)

    //@Query("SELECT * FROM account WHERE accountName = :name ")
    //fun getProfile(name: String): Flow<Account>



}


// deprecated beacuse it was causing issues
@Dao
interface SessionDao{

    //@Insert
    //suspend fun setSession(session: Session)
    //@Query("SELECT * from session WHERE accountName = :accountName")
   // fun getSession(accountName: String): Flow<Session>




}