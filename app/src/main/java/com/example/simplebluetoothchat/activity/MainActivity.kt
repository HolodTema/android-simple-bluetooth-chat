package com.example.simplebluetoothchat.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.domain.model.BluetoothModeModel
import com.example.simplebluetoothchat.ui.navigation.BluetoothModeScreenRoute
import com.example.simplebluetoothchat.ui.navigation.ChatScreenRoute
import com.example.simplebluetoothchat.ui.navigation.DeviceListScreenRoute
import com.example.simplebluetoothchat.ui.screen.BluetoothModeScreen
import com.example.simplebluetoothchat.ui.screen.ChatScreen
import com.example.simplebluetoothchat.ui.screen.DeviceListScreen
import com.example.simplebluetoothchat.ui.theme.SimpleBluetoothChatTheme
import com.example.simplebluetoothchat.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleBluetoothChatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = BluetoothModeScreenRoute,
                        modifier = Modifier
                            .padding(innerPadding)
                    ) {
                        composable<BluetoothModeScreenRoute> {
                            BluetoothModeScreen { mode ->
                                navController.navigate(DeviceListScreenRoute)
                            }
                        }
                        composable<DeviceListScreenRoute> {
                            DeviceListScreen(
                                bluetoothMode = BluetoothModeModel.BluetoothClient,
                                onDeviceSelected = {
                                },
                                onBack = {

                                }
                            )
                        }
                        composable<ChatScreenRoute> {
                            ChatScreen()
                        }
                    }
                }
            }
        }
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
    SimpleBluetoothChatTheme {
        Greeting("Android")
    }
}