package com.example.domain.usecase

import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetBondedDevicesUseCase @Inject constructor(
    private val bluetoothRepository: BluetoothRepository
) {

    suspend operator fun invoke(): List<BluetoothDeviceModel>? {
        return bluetoothRepository.getBondedDevices()
    }
}