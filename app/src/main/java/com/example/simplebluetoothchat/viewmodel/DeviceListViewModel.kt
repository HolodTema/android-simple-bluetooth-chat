package com.example.simplebluetoothchat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.usecase.GetBondedDevicesUseCase
import com.example.domain.usecase.GetScannedDevicesUseCase
import com.example.domain.usecase.LaunchBluetoothScanUseCase
import com.example.domain.usecase.StopBluetoothScanUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class DeviceListViewModel @Inject constructor(
    private val getBondedDevicesUseCase: GetBondedDevicesUseCase,
    private val launchBluetoothScanUseCase: LaunchBluetoothScanUseCase,
    private val stopBluetoothScanUseCase: StopBluetoothScanUseCase,
    private val getScannedDevicesUseCase: GetScannedDevicesUseCase
) : ViewModel() {

    private val _stateFlowScreenState = MutableStateFlow<ScreenState>(ScreenState.Loading)
    val stateFlowScreenState = _stateFlowScreenState.asStateFlow()

    init {
        viewModelScope.launch {
            getScannedDevicesUseCase().collect { bluetoothDeviceModel ->
                val screenState = stateFlowScreenState.value
                if (screenState is ScreenState.Success) {
                    val newScreenState = screenState.copy(
                        scannedDevices = screenState.scannedDevices.plus(bluetoothDeviceModel)
                    )
                    _stateFlowScreenState.value = newScreenState
                }
            }
        }

        findDevices()
    }

    fun findDevices() {
        _stateFlowScreenState.value = ScreenState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            val bondedDevices = getBondedDevicesUseCase()

            val isSuccessfulScanStarted = launchBluetoothScanUseCase()

            val isSuccessful = (bondedDevices != null) && isSuccessfulScanStarted

            withContext(Dispatchers.Main) {
                if (isSuccessful) {
                    _stateFlowScreenState.update { screenState ->
                        if (screenState is ScreenState.Success) {
                            screenState.copy(
                                bondedDevices = bondedDevices
                            )
                        }
                        else {
                            ScreenState.Success(bondedDevices, emptyList())
                        }
                    }
                } else {
                    _stateFlowScreenState.value = ScreenState.Error
                }
            }
        }
    }

    override fun onCleared() {
        stopBluetoothScanUseCase()
        super.onCleared()
    }

    sealed class ScreenState {
        data object Loading : ScreenState()
        data object Error : ScreenState()
        data class Success(
            val bondedDevices: List<BluetoothDeviceModel>,
            val scannedDevices: List<BluetoothDeviceModel>
        ) : ScreenState()
    }
}

