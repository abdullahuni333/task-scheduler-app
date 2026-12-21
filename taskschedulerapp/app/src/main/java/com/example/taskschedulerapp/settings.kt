package com.example.taskschedulerapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.taskschedulerapp.ui.theme.TaskSchedulerAppTheme
import org.intellij.lang.annotations.JdkConstants

data class profile(
    var breakLength: Int,
    var workLength: Int,
    var bigBreakLength: Int,
    var location: String

    )
@Composable
fun SettingsPage(navController: NavHostController, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false)}

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "settings",
            fontSize = 30.sp,
            modifier = modifier
        )
        TextField(
            state = rememberTextFieldState(initialText = ""),
            label = {Text("enter profile name") },
            modifier = Modifier.width(200.dp)

        )
        Button(onClick = {expanded =true})
        {Text("choose work time length")}
        DropdownMenu(expanded = expanded, onDismissRequest = {expanded =false}, modifier = Modifier,
            DpOffset(150.dp,10.dp)){
            DropdownMenuItem(
                text = { Text("1:00") },
                onClick = { }
            )
            DropdownMenuItem(
                text = { Text("5:00") },
                onClick = { }
            )

        }

    }
}

