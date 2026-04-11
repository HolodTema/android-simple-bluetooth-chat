package com.example.data.repository

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.graphics.Color.blue
import android.os.Build
import androidx.annotation.RequiresPermission
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BluetoothRepositoryImpl @Inject constructor(
    private val bluetoothAdapter: BluetoothAdapter?
) : BluetoothRepository {

    private val _sharedFlowDiscoveredDevices = MutableSharedFlow<BluetoothDeviceModel>()
    override val sharedFlowDiscoveredDevices: SharedFlow<BluetoothDeviceModel>
        get() = _sharedFlowDiscoveredDevices.asSharedFlow()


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

    @RequiresPermission(Manifest.permission.BLUETOOTH_SCAN)
    override suspend fun launchBluetoothScan(): Boolean {
        if (bluetoothAdapter == null) {
            return false
        }
        bluetoothAdapter.startDiscovery()
        return true
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_SCAN)
    override suspend fun stopBluetoothScan() {
        bluetoothAdapter?.cancelDiscovery()
    }
}