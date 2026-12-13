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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityCompat.requestPermissions
import androidx.core.content.ContextCompat
import com.example.taskschedulerapp.ui.theme.TaskSchedulerAppTheme
import kotlinx.coroutines.Delay
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.w3c.dom.Text
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskSchedulerAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Apptitle(
                        name = "task scheduler",
                        modifier = Modifier.padding(innerPadding)
                    )
                    //var taskslist = remember { mutableStateListOf<Task>() }
                    //taskStructure(tasks = taskslist, modifier = Modifier.padding(innerPadding))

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


fun ApiCall(): metroAPI {
    val metroUrl = "https://api.open-meteo.com/v1/"
    val retrofit = Retrofit.Builder().addConverterFactory(ScalarsConverterFactory.create()).baseUrl(metroUrl).build()
    val apicall = retrofit.create(metroAPI::class.java)

    return apicall
}
interface metroAPI{
    @GET("forecast")
    suspend fun getForecast(
        @Query("latitude")latitude: Double,
        @Query("longitude")longitude: Double,
        @Query("hourly")forecastMode: String,
        @Query("models")metModel: String,
        @Query("forecast_days")forecastLength: Int
    ): String



}
@Composable
fun forecastDisplay(){
    var apicall = ApiCall()

    var test by remember { mutableStateOf("test") }
    LaunchedEffect(0) {

        launch{

            test = apicall.getForecast(latitude =51.5085 ,
                longitude = -0.1257,
                forecastMode = "temperature_2m",
                metModel = "ukmo_seamless",
                forecastLength = 1)

        }

    }
    Text(
        text = "$test"
    )
}
@Composable
fun Apptitle(name: String, modifier: Modifier = Modifier) {
    var taskslist = remember { mutableStateListOf<Task>() }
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
//    Text(
//        text = "guh!",
//        fontSize = 30.sp,
//        modifier = modifier.border(width = 2.dp, color = Color.Blue).padding(all = 1.dp),
//        )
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


    }

}

@Composable
fun TaskRowStructure(task: Task, modifier: Modifier = Modifier){
    var checked by remember { mutableStateOf(false) }

    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceEvenly

    ) {

        //Text(
            //text = "new task",
            //fontSize = 20.sp,
            //textAlign = TextAlign.End,
        //)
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
fun Box(stats: String, modifier: Modifier = Modifier) {

    Text(
        text = "$stats!",
        fontSize = 30.sp,
        modifier = modifier.border(width = 2.dp, color = Color.Blue).padding(all = 5.dp),
        )
}

@Composable
fun PomodoroTimer(modifier: Modifier = Modifier){
    var secondCount by remember{mutableStateOf(10)}
    var minuteCount by remember{mutableStateOf(0)}
    var pomodoroCount by remember { mutableStateOf(0) }
    var increment by remember { mutableStateOf(0) }
    var status by remember { mutableStateOf("beginning") }
    var breakState by remember { mutableStateOf(false) }
    var allowCount by remember{mutableStateOf(true)}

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

@Preview(showBackground = true)
@Composable
fun Preview() {
    TaskSchedulerAppTheme {
        Apptitle("name")
        var taskslist = remember { mutableStateListOf<Task>() }
        taskStructure(tasks = taskslist)
        TaskRowStructure(task = Task("new task"))
    }
}
