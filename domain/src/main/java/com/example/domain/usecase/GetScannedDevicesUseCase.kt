package com.example.domain.usecase

import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothScanRepository
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject

class GetScannedDevicesUseCase @Inject constructor(
    private val bluetoothScanRepository: BluetoothScanRepository
) {

    operator fun invoke(): SharedFlow<BluetoothDeviceModel> {
        return bluetoothScanRepository.sharedFlowDiscoveredDevices
    }
}