package com.example.data.repository

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.graphics.Color.blue
import android.os.Build
import androidx.annotation.RequiresPermission
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BluetoothRepositoryImpl @Inject constructor(
    private val bluetoothAdapter: BluetoothAdapter?
) : BluetoothRepository {

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    override suspend fun getSelfBluetoothDevice(): BluetoothDeviceModel? {
        if (bluetoothAdapter == null) {
            return null
        }

        val name = bluetoothAdapter.name
        val address = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            "02:00:00:00:00:00"
        }
        else {
            // actually getting address requires permission LOCAL_MAC_ADDRESS
            //and this permission is granted only for system apps
            //so, return hardcode
            // bluetoothAdapter.address
            "02:00:00:00:00:00"
        }
        return BluetoothDeviceModel(name, address)
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    override suspend fun getBondedDevices(): List<BluetoothDeviceModel>? {
        if (bluetoothAdapter == null) {
            return null
        }
        return bluetoothAdapter.bondedDevices.map { bondedDevice ->
            BluetoothDeviceModel(
                name = bondedDevice.name,
                address = bondedDevice.address
            )
        }
    }
}