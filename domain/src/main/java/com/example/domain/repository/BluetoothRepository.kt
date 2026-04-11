package com.example.domain.repository

import com.example.domain.model.BluetoothDeviceModel

interface BluetoothRepository {


    suspend fun getSelfBluetoothDevice(): BluetoothDeviceModel?

    suspend fun getBondedDevices(): List<BluetoothDeviceModel>?


}