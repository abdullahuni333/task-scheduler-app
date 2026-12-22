package com.example.taskschedulerapp
import kotlinx.coroutines.flow.Flow



class ProfileRepository(val profileDao: ProfileDao){


    suspend fun setProfile(account: Account){
        profileDao.setProfile(account)
    }


    suspend fun deleteProfile(account: Account){
        profileDao.deleteProfile(account)

    }

}
