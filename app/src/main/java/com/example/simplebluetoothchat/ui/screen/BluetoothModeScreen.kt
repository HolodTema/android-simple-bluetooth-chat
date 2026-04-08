package com.example.simplebluetoothchat.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.BluetoothModeModel
import com.example.simplebluetoothchat.R
import com.example.simplebluetoothchat.ui.navigation.BluetoothModeScreenRoute
import com.example.simplebluetoothchat.ui.theme.SimpleBluetoothChatTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BluetoothModeScreen(onModeChosen: (BluetoothModeModel) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Bluetooth chat")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text(
                text = "Choose bluetooth mode:",
                fontSize = 24.sp,
                modifier = Modifier
                    .padding(bottom = 48.dp)
            )

            CardBluetoothClient {
                onModeChosen(BluetoothModeModel.BluetoothClient)
            }
            Spacer(
                modifier = Modifier
                    .height(16.dp)
            )
            CardBluetoothPeripheral {
                onModeChosen(BluetoothModeModel.BluetoothPeripheral("some name"))
            }
        }
    }

}

@Composable
fun CardBluetoothClient(onChosen: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable {
                onChosen()
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_bluetooth_client),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(48.dp)
            )
            Text(
                text = stringResource(R.string.bluetooth_client),
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier
                    .padding(top = 16.dp)
            )
            Text(
                text = stringResource(R.string.find_and_connect_another_device),
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier
                    .padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun CardBluetoothPeripheral(onChosen: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable {
                onChosen()
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_bluetooth_peripheral),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(48.dp)
            )
            Text(
                text = stringResource(R.string.bluetooth_peripheral),
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier
                    .padding(top = 16.dp)
            )
            Text(
                text = stringResource(R.string.listen_bluetototh_to_be_connected),
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier
                    .padding(top = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BluetoothModeScreenPreview() {
    SimpleBluetoothChatTheme {
        BluetoothModeScreen {  }
    }
}