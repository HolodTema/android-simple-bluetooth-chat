package com.example.domain.repository

import com.example.domain.model.BluetoothDeviceModel
import kotlinx.coroutines.flow.SharedFlow

interface BluetoothScanRepository {

    val sharedFlowDiscoveredDevices: SharedFlow<BluetoothDeviceModel>

    suspend fun launchBluetoothScan(): Boolean

    fun stopBluetoothScan()
}