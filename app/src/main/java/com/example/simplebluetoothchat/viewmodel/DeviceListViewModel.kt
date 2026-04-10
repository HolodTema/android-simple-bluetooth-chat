package com.example.simplebluetoothchat.viewmodel

import androidx.lifecycle.ViewModel
import com.example.domain.usecase.GetSelfBluetoothDeviceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DeviceListViewModel @Inject constructor(
    private val getSelfBluetoothDeviceUseCase: GetSelfBluetoothDeviceUseCase
) : ViewModel() {
    private val _stateFlow

    init {
        getSelf
    }
}