package com.example.simplebluetoothchat.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simplebluetoothchat.R
import com.example.simplebluetoothchat.viewmodel.ListenForConnectionViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListenForConnectionScreen(
    viewModel: ListenForConnectionViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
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
                    text = "Device name: ",
                    fontSize = 18.sp,
                    modifier = Modifier
                        .padding(16.dp)
                )
            }
        }
    }
}
