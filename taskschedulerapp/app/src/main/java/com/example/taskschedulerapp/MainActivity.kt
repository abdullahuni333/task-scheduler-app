package com.example.taskschedulerapp

import android.Manifest
import android.R.attr.checked
import android.R.attr.onClick
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.CountDownTimer
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityCompat.requestPermissions
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.taskschedulerapp.ui.theme.TaskSchedulerAppTheme
import kotlinx.coroutines.Delay
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.w3c.dom.Text
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.io.Serial
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowLeft
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardDoubleArrowLeft
import androidx.compose.material.icons.filled.KeyboardDoubleArrowRight
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.ui.NavigationUI.navigateUp
import androidx.savedstate.SavedState


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskSchedulerAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->AppCore(
                    modifier = Modifier.padding(innerPadding)
                )




                    //remenents of the abandoned current location tracking feature
                    //was able to get the permission request but not make a runtime check
                    requestPermissions(
                        this,
                        arrayOf(Manifest.permission.ACCESS_COARSE_LOCATION),
                        1
                    )




                }
            }
        }
    }
}

// handles navigating through screens
@Composable
fun AppCore(modifier : Modifier){

    val navgiation = rememberNavController()
    NavHost(navController = navgiation, startDestination = "AppUI"){
        composable(route = "AppUI"){ AppUI(navgiation,"task scheduler") }
        composable(route = "Box"){ Box(navgiation,"test", modifier = Modifier) }
        composable(route = "SettingsPage"){ SettingsPage(navgiation, modifier = Modifier) }

    }
    Column(verticalArrangement = Arrangement.Bottom,modifier = Modifier.fillMaxSize()) {

        BottomAppBar(modifier.size(350.dp, 50.dp))
        {
            Row(horizontalArrangement = Arrangement.SpaceEvenly,modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = { navgiation.navigate("Box") }) {
                    Icon(
                        imageVector = Icons.Default.KeyboardDoubleArrowLeft,
                        contentDescription = "left"
                    )

                }
                IconButton(onClick = {navgiation.navigateUp()}) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "home"
                    )

                }
                IconButton(onClick = { navgiation.navigate("SettingsPage") }) {
                    Icon(
                        imageVector = Icons.Default.KeyboardDoubleArrowRight,
                        contentDescription = "right"
                    )

                }
            }
        }


    }

}

//builds api call
fun ApiCall(): metroAPI {
    val metroUrl = "https://api.open-meteo.com/v1/"
    val retrofit = Retrofit.Builder().addConverterFactory(Json.asConverterFactory("application/json".toMediaType())).baseUrl(metroUrl).build()
    val APIoutput = retrofit.create(metroAPI::class.java)

    return APIoutput
}

//api call format
interface metroAPI{
    @GET("forecast")
    suspend fun getForecast(
        @Query("latitude")latitude: Double,
        @Query("longitude")longitude: Double,
        @Query("current")forecastMode: String,
        @Query("models")metModel: String,
        @Query("forecast_days")forecastLength: Int
    ): forecastResponse

}
//api Json parsing
@Serializable
data class forecastResponse(
    val latitude: Double,
    val longitude: Double,
    @SerialName("generationtime_ms") val generationTimeMs: Double,
    @SerialName("utc_offset_seconds") val utcOffsetSeconds: Int,
    val timezone: String,
    @SerialName("timezone_abbreviation") val timezoneAbbreviation: String,
    val elevation : Double,
    @SerialName("current_units") val currentUnits: CurrentUnits,
    val current: Current)
@Serializable data class CurrentUnits(
    val time: String,
    val interval: String,
    @SerialName("temperature_2m") val temperature2m: String)

@Serializable data class Current(
    val time: String,
    val interval: Int,
    @SerialName("temperature_2m") val temperature2m: Double
)



@Composable
fun AppUI(navController: NavHostController, name: String, modifier: Modifier = Modifier) {
    var taskslist = rememberSaveable { mutableStateListOf<Task>() }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
    Text(
        text = "$name!",
        fontSize = 30.sp,
        modifier = modifier

    )
        PomodoroTimer()
        forecastDisplay()

    taskStructure(tasks = taskslist)
}
}
data class Task(val title: String)
@Composable
fun taskStructure(tasks: MutableList<Task>, modifier: Modifier = Modifier){


    LazyColumn(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.fillMaxSize().padding(70.dp),
    ) {
        items(tasks) { task ->TaskRowStructure(task) }
        item { Button(onClick = {tasks.add(Task(""))
            })
        {Text("add task")}}
        item { Button(onClick = {if(!tasks.isEmpty())tasks.removeAt(tasks.lastIndex)
        })
        {Text("remove task")}}


    }

}

@Composable
fun TaskRowStructure(task: Task, modifier: Modifier = Modifier){
    var checked by rememberSaveable { mutableStateOf(false) }

    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceEvenly

    ) {
        TextField(
            state = rememberTextFieldState(initialText = ""),
            label = { Text("task") },
            modifier = Modifier.width(200.dp)

        )

        Checkbox(checked = checked, onCheckedChange = { checked = it },
            modifier = Modifier.padding(16.dp)
        )




    }


}




@Composable
fun PomodoroTimer(modifier: Modifier = Modifier){
    //time counting
    var secondCount by rememberSaveable{mutableStateOf(10)}
    var minuteCount by rememberSaveable{mutableStateOf(0)}
    // this is the total pomodoros in a session
    var pomodoroCount by rememberSaveable { mutableStateOf(0) }
    // increment counts up until 4 pomodoros are reached then resettting
    var increment by rememberSaveable { mutableStateOf(0) }
    var status by rememberSaveable { mutableStateOf("beginning") }
    var breakState by rememberSaveable { mutableStateOf(false) }
    var allowCount by rememberSaveable{mutableStateOf(true)}

    LaunchedEffect(0) {

        while (allowCount) {
            delay(1000)
            secondCount--
            if (secondCount == 0 && minuteCount >0){
                secondCount = 59
                minuteCount --



            }
            else if (minuteCount==0 && secondCount == 0 && breakState  && increment == 4){
                status = "big break"
                secondCount = 30
                minuteCount = 0
                increment = 0
                breakState = false
            }
            else if (minuteCount==0 && secondCount == 0 && breakState && increment<4){
                status = "small break"
                secondCount = 5
                minuteCount = 0
                breakState = false

            }
           else  if (minuteCount ==0 && secondCount == 0 && !breakState){
                status = "work"
                breakState = true
                secondCount = 25
                minuteCount = 0
                pomodoroCount++
                increment++

            }

        }

    }
    Text(

        text = "$minuteCount:$secondCount,pomodoro count:$pomodoroCount",
        fontSize = 30.sp,
        modifier = modifier

    )
    Text(

        text = "status:$status",
        fontSize = 30.sp,
        modifier = modifier

    )
}

// this calls and displays the results of the temperature api call
@Composable
fun forecastDisplay(){
    var apicall = ApiCall()

    var forecastLocation ="ukmo_seamless"

    var currentTemp by rememberSaveable { mutableStateOf("waiting for temperature readings") }

    LaunchedEffect(0) {

        launch{

            var output = apicall.getForecast(latitude =51.5085 ,
                longitude = -0.1257,
                forecastMode = "temperature_2m",
                metModel = forecastLocation,
                forecastLength = 1)

            currentTemp = output.current.temperature2m.toString()
        }

    }

    Text(
        text = "$currentTemp"
    )
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    TaskSchedulerAppTheme {
        AppCore(modifier = Modifier)
        var taskslist = remember { mutableStateListOf<Task>() }
        taskStructure(tasks = taskslist)
        TaskRowStructure(task = Task("new task"))
    }
}
