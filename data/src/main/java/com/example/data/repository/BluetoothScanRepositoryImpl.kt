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
import android.util.Log
import android.util.Log.d
import androidx.annotation.RequiresPermission
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import com.example.domain.repository.BluetoothScanRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BluetoothScanRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val bluetoothAdapter: BluetoothAdapter?
) : BluetoothScanRepository {

    private var receiver: BroadcastReceiver? = null


    //replay = 1 means buffer size = 1
    //extraBufferCapacity means buffer size is still 1, no more
    // onBufferOverflow - if there is a value in a buffer, and the new value is here,
    // we rewrite the old value
    //
    //so, that configuration means, we can tryEmit() values even if there are no subscribers
    private val _sharedFlowDiscoveredDevices = MutableSharedFlow<BluetoothDeviceModel>(
        replay = 1,
        extraBufferCapacity = 0,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    override val sharedFlowDiscoveredDevices: SharedFlow<BluetoothDeviceModel>
        get() = _sharedFlowDiscoveredDevices.asSharedFlow()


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

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    private fun listenForScannedDevices() {
        if (receiver != null) {
            context.unregisterReceiver(receiver)
        }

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

                        device?.let {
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