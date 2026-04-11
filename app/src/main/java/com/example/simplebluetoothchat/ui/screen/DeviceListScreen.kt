package com.example.simplebluetoothchat.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.domain.model.BluetoothDeviceModel
import com.example.simplebluetoothchat.R
import com.example.simplebluetoothchat.ui.screen.ScreenStateSuccess
import com.example.simplebluetoothchat.ui.theme.SimpleBluetoothChatTheme
import com.example.simplebluetoothchat.viewmodel.DeviceListViewModel
import com.example.simplebluetoothchat.viewmodel.DeviceListViewModel.ScreenState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceListScreen(
    viewModel: DeviceListViewModel = hiltViewModel(),
    onDeviceSelected: (BluetoothDeviceModel) -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.stateFlowScreenState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.devices_you_can_connect))
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_back),
                            contentDescription = null,
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        when (state) {
            is ScreenState.Loading -> {
                ScreenStateLoading(paddingValues)
            }

            is ScreenState.Error -> {
                ScreenStateError(paddingValues) {
                    viewModel.findDevices()
                }
            }

            is ScreenState.Success -> {
                val bondedDevices = (state as ScreenState.Success).bondedDevices
                val scannedDevices = (state as ScreenState.Success).scannedDevices
                ScreenStateSuccess(paddingValues, bondedDevices, scannedDevices, onDeviceSelected)
            }
        }


    }
}

@Composable
private fun ScreenStateLoading(paddingValues: PaddingValues) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        CircularProgressIndicator()
    }
}


@Composable
private fun ScreenStateSuccess(
    paddingValues: PaddingValues,
    bondedDevices: List<BluetoothDeviceModel>,
    scannedDevices: List<BluetoothDeviceModel>,
    onDeviceSelected: (BluetoothDeviceModel) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.bonded_devices)
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(bottom = 16.dp)
        ) {
            items(bondedDevices) {
                DeviceCard(it) {
                    onDeviceSelected(it)
                }
                Spacer(
                    modifier = Modifier
                        .height(8.dp)
                )
            }
        }

        Text(
            text = stringResource(R.string.scanned_devices)
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(scannedDevices) {
                DeviceCard(it) {
                    onDeviceSelected(it)
                }
                Spacer(
                    modifier = Modifier
                        .height(8.dp)
                )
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

@Composable
private fun ScreenStateError(paddingValues: PaddingValues, onTryAgain: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.unable_to_listen_bluetooth)
        )
        Button(
            onClick = onTryAgain,
            modifier = Modifier
                .padding(top = 16.dp)
        ) {
            Text(stringResource(R.string.try_again))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ScreenStateErrorPreview() {
    SimpleBluetoothChatTheme {
        ScreenStateError(PaddingValues(0.dp)) { }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ScreenStateSuccessPreview() {
    SimpleBluetoothChatTheme {
        val bondedDevices = listOf(
            BluetoothDeviceModel("airpods 3", "00:1A:2B:3C:4D:5E"),
            BluetoothDeviceModel("iphone 17", "00:1A:2B:3C:4D:5E"),
            BluetoothDeviceModel("samsung s22 FE", "00:1A:2B:3C:4D:5E"),
            BluetoothDeviceModel("JBL TUNE 380BT", "00:1A:2B:3C:4D:5E"),
        )
        ScreenStateSuccess(PaddingValues(0.dp), bondedDevices, bondedDevices) {

        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ScreenStateLoadingPreview() {
    SimpleBluetoothChatTheme {
        ScreenStateLoading(PaddingValues(0.dp))
    }
}