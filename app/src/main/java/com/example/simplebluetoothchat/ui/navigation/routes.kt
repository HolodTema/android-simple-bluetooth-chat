package com.example.simplebluetoothchat.ui.navigation

sealed class Route(val route: String) {
    data object BluetoothModeRoute : Route("bluetoothModeRoute")

    data class DeviceListRoute(val mode: String) : Route("deviceListRoute/{mode}") {
        fun passMode(): String {
            return "deviceListRoute/$mode"
        }
    }

    data object ListenForConnectionRoute : Route("listenForConnectionRoute")

    data object ChatRoute : Route("chatRoute")
}