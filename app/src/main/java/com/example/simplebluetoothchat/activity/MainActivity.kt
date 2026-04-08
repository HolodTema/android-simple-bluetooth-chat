package com.example.simplebluetoothchat.activity

import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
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
import com.example.simplebluetoothchat.util.PermissionHelper
import com.example.simplebluetoothchat.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleBluetoothChatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BluetoothPermissionsLaunchedEffect()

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
                                    navController.popBackStack()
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

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String?>,
        grantResults: IntArray,
        deviceId: Int
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId)
        if (requestCode == PermissionHelper.REQUEST_CODE) {
            val isAllGranted = grantResults.all {
                it == PackageManager.PERMISSION_GRANTED
            }
            if (isAllGranted) {

            }
            else {
                showPermissionExplaining()
            }
        }
    }

    private fun requestPermissions() {
        val permissions = PermissionHelper.getPermissionsList(applicationContext)
        if (permissions.isNotEmpty()) {
            ActivityCompat.requestPermissions(
                this,
                permissions.toTypedArray(),
                PermissionHelper.REQUEST_CODE
            )
        }
    }

    private fun showPermissionExplaining() {
        Toast.makeText(this, "App cannot work without these permissions. App will be closed", Toast.LENGTH_LONG).show()
        lifecycleScope.launch(Dispatchers.IO) {
            delay(3000L)
            withContext(Dispatchers.Main) {
                finish()
            }
        }
    }
}

@Composable
fun BluetoothPermissionsLaunchedEffect() {
    val context = LocalContext.current
    val activity = context as? Activity

    val allPermissionsGranted by remember {
        mutableStateOf(false)
    }
    val mustShowRationale by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        if (activity != null) {
            val permissionsToRequest = PermissionHelper.getPermissionsList(context)
            
        }
    }
}
