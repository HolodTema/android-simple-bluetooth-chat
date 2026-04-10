package com.example.simplebluetoothchat.ui.navigation

sealed class Route(val route: String) {
    data object BluetoothModeRoute : Route("bluetoothModeRoute")

    data object DeviceListRoute : Route("deviceListRoute")

    data object ListenForConnectionRoute : Route("listenForConnectionRoute")

    data object ChatRoute : Route("chatRoute")
}