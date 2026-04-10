package com.example.domain.usecase

import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.repository.BluetoothRepository
import javax.inject.Inject


class GetSelfBluetoothDeviceUseCase @Inject constructor(
    private val bluetoothRepository: BluetoothRepository
) {

    suspend operator fun invoke(): BluetoothDeviceModel? {
        return bluetoothRepository.getSelfBluetoothDevice()
    }
}