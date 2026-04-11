package com.example.data.repository

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Color.blue
import android.os.Build
import android.util.Log.d
import androidx.annotation.RequiresPermission
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BluetoothRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val bluetoothAdapter: BluetoothAdapter?
) : BluetoothRepository {

    private var receiver: BroadcastReceiver? = null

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
        } else {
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

    @RequiresPermission(allOf = [Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT])
    override suspend fun launchBluetoothScan(): Boolean {
        if (bluetoothAdapter == null) {
            return false
        }
        listenForScannedDevices()
        bluetoothAdapter.startDiscovery()
        return true
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_SCAN)
    override fun stopBluetoothScan() {
        receiver?.let {
            context.unregisterReceiver(receiver)
            receiver = null
        }
        bluetoothAdapter?.cancelDiscovery()
    }

    @RequiresPermission(android.Manifest.permission.BLUETOOTH_CONNECT)
    private fun listenForScannedDevices() {
        receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                when (intent?.action) {
                    BluetoothDevice.ACTION_FOUND -> {
                        val device = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            intent.getParcelableExtra(
                                BluetoothDevice.EXTRA_DEVICE,
                                BluetoothDevice::class.java
                            )
                        } else {
                            intent.getParcelableExtra<BluetoothDevice>(BluetoothDevice.EXTRA_DEVICE)
                        }

                        device?.let  {
                            val bluetoothDeviceModel = BluetoothDeviceModel(
                                device.name ?: "unrecognized name",
                                device.address ?: "unrecognized address"
                            )
                            _sharedFlowDiscoveredDevices.tryEmit(bluetoothDeviceModel)
                        }
                    }
                }
            }
        }

        val intentFilter = IntentFilter(BluetoothDevice.ACTION_FOUND)
        context.registerReceiver(receiver, intentFilter)
    }
}