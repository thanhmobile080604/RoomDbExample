package org.examples.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.examples.demo.data.AppDatabase
import org.examples.demo.data.Vehicle
import org.examples.demo.ui.theme.RoomDbExampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomDbExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        val database = AppDatabase.getDatabase(applicationContext)
        val vehicleDao = database.vehicleDao()
        runBlocking {
            launch() {
                vehicleDao.insertVehicle(Vehicle(vin="ABCD123PQLM", make="FORD", model="S123", year=2025 ))
                vehicleDao.insertVehicle(Vehicle(vin="ABXY567PQLM", make="MBRD", model="X125", year=2024 ))

            }
        }

        val myvehicles = vehicleDao.getAllVehicles()



    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RoomDbExampleTheme {
        Greeting("Android")
    }
}