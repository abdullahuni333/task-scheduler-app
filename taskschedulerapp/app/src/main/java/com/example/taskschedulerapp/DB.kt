package com.example.taskschedulerapp

import android.content.Context
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Room
import androidx.room.RoomDatabase



//database for app
@Database(entities = [Account::class, Session::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun ProfileDao(): ProfileDao
    //abstract fun SessionDao(): SessionDao

    companion object{

    @Volatile
    private var INSTANCE: AppDatabase? = null
    fun getDatabase(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "App_Database"
            )
                .build()
            INSTANCE = instance
            instance

        }
    }
}
}







//handles the profile inserting
@Entity(tableName = "Account")
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val accountName: String,
    val workLength: Int,
    val breakLength: Int,
    val bigBreakLength: Int,
    val location: String
)

// unused but would've handled the sessions
@Entity(tableName = "Session")
data class Session(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val accountName: String,
    val pomodoros: Int,
)