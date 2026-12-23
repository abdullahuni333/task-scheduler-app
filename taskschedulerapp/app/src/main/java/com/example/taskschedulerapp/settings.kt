package com.example.taskschedulerapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldState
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
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import androidx.room.Entity
import com.example.taskschedulerapp.ui.theme.TaskSchedulerAppTheme
import org.intellij.lang.annotations.JdkConstants

@Entity(tableName = "Account")
data class Profile(
    var profileName : String,
    var workLength: Int,
    var breakLength: Int,
    var bigBreakLength: Int,
    var location: String

    )
var ProfileDefault = Profile("name",1,1,1,"Japan")

@Composable
fun SettingsPage(navController: NavHostController, modifier: Modifier = Modifier,profile: Profile,viewModel: ProfileViewModel) {
    var workExpanded by remember { mutableStateOf(false)}
    var breakExpanded by remember { mutableStateOf(false)}
    var bigBreakExpanded by remember { mutableStateOf(false)}
    var locationExpanded by remember { mutableStateOf(false)}
    var profileChoiceExpanded by remember { mutableStateOf(false)}
    var textEntry  by remember { mutableStateOf("")}





    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "settings",
            fontSize = 30.sp,
            modifier = modifier
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()){

            TextField(
                value =textEntry,
                onValueChange = {textEntry= it},
                label = {Text("enter profile name") },
                modifier = Modifier.width(200.dp)

            )

            //work length
            Button(onClick = {workExpanded =true})
            {Text("choose work time length")}
            DropdownMenu(expanded = workExpanded, onDismissRequest = {workExpanded =false}, modifier = Modifier,
                DpOffset(150.dp,10.dp)){
                DropdownMenuItem(
                    text = { Text("1:00") },
                    onClick = {profile.workLength = 10 }
                )
                DropdownMenuItem(
                    text = { Text("5:00") },
                    onClick = {profile.workLength = 5 }
                )
                DropdownMenuItem(
                    text = { Text("10:00") },
                    onClick = {profile.workLength = 10 }
                )
                DropdownMenuItem(
                    text = { Text("15:00") },
                    onClick = {profile.workLength = 15 }
                )
                DropdownMenuItem(
                    text = { Text("25:00") },
                    onClick = {profile.workLength = 25 }
                )
                DropdownMenuItem(
                    text = { Text("30:00") },
                    onClick = {profile.workLength = 30 }
                )

            }
            //break time length
            Button(onClick = {breakExpanded =true})
            {Text("choose break time length")}
            DropdownMenu(expanded = breakExpanded, onDismissRequest = {breakExpanded =false}, modifier = Modifier,
                DpOffset(150.dp,10.dp)){
                DropdownMenuItem(
                    text = { Text("1:00") },
                    onClick = {profile.breakLength = 1 }
                )
                DropdownMenuItem(
                    text = { Text("5:00") },
                    onClick = {profile.breakLength = 5 }
                )

            }

            // big break time length
            Button(onClick = {bigBreakExpanded =true})
            {Text("choose long break time length")}
            DropdownMenu(expanded = bigBreakExpanded, onDismissRequest = {bigBreakExpanded =false}, modifier = Modifier,
                DpOffset(150.dp,10.dp)){
                DropdownMenuItem(
                    text = { Text("1:00") },
                    onClick = {profile.bigBreakLength = 1 }
                )
                DropdownMenuItem(
                    text = { Text("10:00") },
                    onClick = {profile.bigBreakLength = 10 }
                )

            }
            // preferred location
            Button(onClick = {locationExpanded =true})
            {Text("location of profile")}
            DropdownMenu(expanded = locationExpanded, onDismissRequest = {locationExpanded =false}, modifier = Modifier,
                DpOffset(150.dp,10.dp)){
                DropdownMenuItem(
                    text = { Text("UK") },
                    onClick = {profile.location = "UK" }
                )
                DropdownMenuItem(
                    text = { Text("Japan") },
                    onClick = {profile.location = "JAPAN" }
                )

            }
            // saves and inserts profile to database
            Button(onClick = {

                profile.profileName = textEntry
                val savedAccount = Account(0,
                    accountName = profile.profileName,
                    workLength = profile.workLength,
                    breakLength =  profile.breakLength,
                    bigBreakLength = profile.bigBreakLength,
                    location = profile.location
                    )
                viewModel.setProfile(savedAccount)
                //sets saved account as the default
                ProfileDefault = profile}){
                Text("save profile")

            }






            //buttons removed to clean up ui

//            Button(onClick = {
//
//                //attempted account deletion feature but did not have enough time to implement correctly
//                val savedAccount = Account(0,
//                    accountName = ProfileDefault.profileName,
//                    workLength = ProfileDefault.workLength,
//                    breakLength =  ProfileDefault.breakLength,
//                    bigBreakLength = ProfileDefault.bigBreakLength,
//                    location = ProfileDefault.location
//                )
//                viewModel.deleteProfile(savedAccount)}){
//                Text("delete current profile")
//
//            }


//
//            Button(onClick = {profileChoiceExpanded = true})
//            {Text("Choose profile")}
//            DropdownMenu(expanded = profileChoiceExpanded, onDismissRequest = {profileChoiceExpanded =false}, modifier = Modifier,
//                DpOffset(150.dp,10.dp)){
//                DropdownMenuItem(
//                    text = { Text("1:00") },
//                    onClick = {}
//                )
//                DropdownMenuItem(
//                    text = { Text("5:00") },
//                    onClick = {}
//                )


//            }

        }
    }
}

