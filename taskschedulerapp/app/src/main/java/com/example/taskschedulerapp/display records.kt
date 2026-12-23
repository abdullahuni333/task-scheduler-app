package com.example.taskschedulerapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.room.Entity



// place holder to demonstrate idea for app

@Composable
fun StatsDisplay(
    navController: NavHostController, modifier: Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "stat display",
            fontSize = 30.sp,
            modifier = modifier

        )
        Text(
            text = "stats would've gone here",
            fontSize = 30.sp,
            modifier = modifier.border(width = 2.dp, color = Color.Blue).padding(all = 5.dp),
        )
    }
}