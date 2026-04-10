package com.example.simplebluetoothchat.activity

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.domain.model.BluetoothModeModel
import com.example.simplebluetoothchat.R
import com.example.simplebluetoothchat.ui.navigation.BluetoothModeScreenRoute
import com.example.simplebluetoothchat.ui.navigation.ChatScreenRoute
import com.example.simplebluetoothchat.ui.navigation.DeviceListScreenRoute
import com.example.simplebluetoothchat.ui.navigation.Route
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

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { mapPermissions ->
        val allGranted = mapPermissions.values.all { it }

        if (allGranted) {
            startAppLogic()
        } else {
            //check if explaining is needed
            val shouldShowRationale = mapPermissions.keys.any { permission ->
                shouldShowRequestPermissionRationale(permission)
            }

            if (shouldShowRationale) {
                showRationaleDialog()
            } else {
                openAppSettings()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleBluetoothChatTheme {
                CheckPermissionsAndLaunch(
                    onPermissionsGranted = {
                        startAppLogic()
                    },
                    onRequestPermissions = { permissions ->
                        permissionLauncher.launch(permissions.toTypedArray())
                    }
                )
            }
        }
    }

    private fun startAppLogic() {
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = Route.BluetoothModeRoute.route,
            ) {
                composable(Route.BluetoothModeRoute.route) {
                    BluetoothModeScreen { mode ->
                        navController.navigate(Route.DeviceListRoute(mode).passMode())
                    }
                }
                composable(Route.DeviceListRoute("client").passMode()) {
                    DeviceListScreen(
                        bluetoothMode = BluetoothModeModel.BluetoothClient,
                        onDeviceSelected = {
                        },
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(Route.ChatRoute.route) {
                    ChatScreen()
                }
            }
        }
    }

    private fun showRationaleDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.provide_permissions))
            .setMessage(getString(R.string.app_cannot_work_without_permissions))
            .setPositiveButton(getString(R.string.ok)) { _, _ ->
                val permissions = PermissionHelper.getPermissionsList(applicationContext)
                permissionLauncher.launch(permissions.toTypedArray())
            }
            .setNegativeButton(getString(R.string.close_app)) { _, _ ->
                finish()
            }
            .show()
    }

    private fun openAppSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", packageName, null)
        }
        startActivity(intent)
    }
}

@Composable
fun CheckPermissionsAndLaunch(
    onPermissionsGranted: () -> Unit,
    onRequestPermissions: (List<String>) -> Unit
) {
    val permissions = PermissionHelper.getPermissionsList(LocalContext.current)
    LaunchedEffect(Unit) {
        if (permissions.isEmpty()) {
            onPermissionsGranted()
        }
        else {
            onRequestPermissions(permissions)
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
    ) {
        CircularProgressIndicator()
    }
}