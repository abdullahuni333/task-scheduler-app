package com.example.taskschedulerapp

import android.content.Context
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider.NewInstanceFactory.Companion.instance
import androidx.navigation.NavHostController
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver


@Composable
fun Box(navController: NavHostController, stats: String, modifier: Modifier) {

    Text(
        text = "$stats!",
        fontSize = 30.sp,
        modifier = modifier.border(width = 2.dp, color = Color.Blue).padding(all = 5.dp),
    )
}

@Database(entities = [Account::class, Session::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun ProfileDao(): ProfileDao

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








@Entity(tableName = "Account")
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val accountName: String,
    val workLength: Int,
    val breakLength: Int,
    val bigBreakLength: Int,
    val location: String
)

@Entity(tableName = "session")
data class Session(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val accountName: String,
    val pomodoros: Int,
    val tasks: Int,
    val temperature: String,
    val date: String
)