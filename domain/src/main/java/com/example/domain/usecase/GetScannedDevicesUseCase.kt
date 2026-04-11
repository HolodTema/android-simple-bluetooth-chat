package com.example.domain.usecase

import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject

class GetScannedDevicesUseCase @Inject constructor(
    private val bluetoothRepository: BluetoothRepository
) {

    operator fun invoke(): SharedFlow<BluetoothDeviceModel> {
        return bluetoothRepository.sharedFlowDiscoveredDevices
    }
}