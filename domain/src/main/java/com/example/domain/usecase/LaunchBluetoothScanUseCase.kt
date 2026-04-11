package com.example.domain.usecase

import com.example.domain.repository.BluetoothScanRepository
import javax.inject.Inject

class LaunchBluetoothScanUseCase @Inject constructor(
    private val bluetoothScanRepository: BluetoothScanRepository
) {

    suspend operator fun invoke(): Boolean {
        return bluetoothScanRepository.launchBluetoothScan()
    }
}