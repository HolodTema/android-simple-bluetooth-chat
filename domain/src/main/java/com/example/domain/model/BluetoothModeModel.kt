package com.example.domain.model

sealed class BluetoothModeModel {
    // devices, which scan and connect to other devices manually
    data object BluetoothClient : BluetoothModeModel()

    // devices, which listen for connection
    data class BluetoothPeripheral(val name: String) : BluetoothModeModel()
}