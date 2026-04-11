package com.example.domain.usecase

import com.example.domain.repository.BluetoothRepository
import javax.inject.Inject

class LaunchBluetoothScanUseCase @Inject constructor(
    private val bluetoothRepository: BluetoothRepository
) {

    suspend operator fun invoke(): Boolean {
        return bluetoothRepository.launchBluetoothScan()
    }
}