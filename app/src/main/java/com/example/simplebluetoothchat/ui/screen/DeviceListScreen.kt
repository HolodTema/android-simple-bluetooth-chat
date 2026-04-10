package com.example.simplebluetoothchat.ui.screen

import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.model.BluetoothModeModel
import com.example.simplebluetoothchat.R

val devices = listOf(
    BluetoothDeviceModel("redmi buds 4 lite", "kdjafkjakdjs"),
    BluetoothDeviceModel("airpods", "kdjafkdagsagajakdjs"),
    BluetoothDeviceModel("galaxy s22 fe", "dasfgfga"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceListScreen(
    bluetoothMode: BluetoothModeModel,
    onDeviceSelected: (BluetoothDeviceModel) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when(bluetoothMode) {
                        is BluetoothModeModel.BluetoothClient -> {
                            Text(stringResource(R.string.devices_you_can_connect))
                        }
                        is BluetoothModeModel.BluetoothPeripheral -> {
                            Text(stringResource(R.string.waiting_for_connection))
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon (
                            painterResource(R.drawable.ic_back),
                            contentDescription = null,
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        when (bluetoothMode) {
            is BluetoothModeModel.BluetoothClient -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    items(devices) {
                        DeviceCard(it) {
                            onDeviceSelected(it)
                        }
                    }
                }
            }

            is BluetoothModeModel.BluetoothPeripheral -> {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(16.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_bluetooth_device),
                        contentDescription = null,
                        modifier = Modifier
                            .size(48.dp)
                    )
                    Text(
                        text = "Other devices have to connect to this device",
                        fontSize = 20.sp,
                        modifier = Modifier
                            .padding(top = 16.dp, bottom = 16.dp)
                    )
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "Device name: ${bluetoothMode.name}",
                            fontSize = 18.sp,
                            modifier = Modifier
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun DeviceCard(device: BluetoothDeviceModel, onClick: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_bluetooth_device),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
            Spacer(
                modifier = Modifier
                    .width(16.dp)
            )
            Column {
                Text(
                    text = device.name,
                    fontSize = 16.sp
                )
                Text(
                    text = device.address,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}