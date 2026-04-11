package com.example.simplebluetoothchat.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.domain.model.BluetoothDeviceModel
import com.example.simplebluetoothchat.R
import com.example.simplebluetoothchat.ui.theme.SimpleBluetoothChatTheme
import com.example.simplebluetoothchat.viewmodel.ListenForConnectionViewModel
import com.example.simplebluetoothchat.viewmodel.ListenForConnectionViewModel.ScreenState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListenForConnectionScreen(
    viewModel: ListenForConnectionViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val screenState by viewModel.stateFlowScreenState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.waiting_for_connection))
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
        when (screenState) {
            ScreenState.Loading -> {
               ScreenStateLoading(paddingValues)
            }

            is ScreenState.Success -> {
                val selfDevice = (screenState as ScreenState.Success).selfDevice
                ScreenStateSuccess(paddingValues, selfDevice)
            }

            ScreenState.Error -> {
                ScreenStateError(paddingValues) {
                    viewModel.loadSelfBluetoothDeviceInfo()
                }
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
private fun ScreenStateSuccess(paddingValues: PaddingValues, bluetoothDeviceModel: BluetoothDeviceModel) {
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
            text = stringResource(R.string.listen_for_connection_caption),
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
                text = "Device name: ${bluetoothDeviceModel.name}",
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(16.dp)
            )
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
        val device = BluetoothDeviceModel("POCO X6 PRO", "02:00:00:00:00")
        ScreenStateSuccess(PaddingValues(0.dp), device)
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ScreenStateLoadingPreview() {
    SimpleBluetoothChatTheme {
        ScreenStateLoading(PaddingValues(0.dp))
    }
}