package com.example.domain.repository

import com.example.domain.model.BluetoothDeviceModel
import kotlinx.coroutines.flow.SharedFlow

interface BluetoothRepository {

    val sharedFlowDiscoveredDevices: SharedFlow<BluetoothDeviceModel>

    suspend fun getSelfBluetoothDevice(): BluetoothDeviceModel?

    suspend fun getBondedDevices(): List<BluetoothDeviceModel>?

    suspend fun launchBluetoothScan(): Boolean

    suspend fun stopBluetoothScan()
}