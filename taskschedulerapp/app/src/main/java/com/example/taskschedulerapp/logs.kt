package com.example.taskschedulerapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Composable
fun Box(navController: NavHostController, stats: String, modifier: Modifier) {

    Text(
        text = "$stats!",
        fontSize = 30.sp,
        modifier = modifier.border(width = 2.dp, color = Color.Blue).padding(all = 5.dp),
    )
}



@Entity(tableName = "account")
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val accountName: String,
    val breakLength: Int,
    val workLength: Int,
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