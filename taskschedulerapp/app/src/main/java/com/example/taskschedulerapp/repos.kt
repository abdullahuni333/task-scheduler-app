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


    //    }
    //    fun getProfile(name: String): Flow<Account>{
    //        return profileDao.getProfile(name)
    //    }



//class SessionRepository (val sessionDao: SessionDao) {

//    suspend fun setSession(session: Session) {
//
//        sessionDao.setSession(session)
//    }
//    fun getSession(accountName : String): Flow<Session>{
//       return sessionDao.getSession(accountName)
//    }
//}