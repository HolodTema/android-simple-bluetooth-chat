package com.example.domain.usecase

import com.example.domain.repository.BluetoothRepository
import javax.inject.Inject

class StopBluetoothScanUseCase @Inject constructor(
    private val bluetoothRepository: BluetoothRepository
) {

    suspend operator fun invoke() {
        bluetoothRepository.stopBluetoothScan()
    }
}