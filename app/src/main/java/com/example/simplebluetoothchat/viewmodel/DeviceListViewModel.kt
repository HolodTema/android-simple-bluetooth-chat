package com.example.simplebluetoothchat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.usecase.GetBondedDevicesUseCase
import com.example.domain.usecase.GetSelfBluetoothDeviceUseCase
import com.example.simplebluetoothchat.ui.screen.ScreenStateSuccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class DeviceListViewModel @Inject constructor(
    private val getBondedDevicesUseCase: GetBondedDevicesUseCase
) : ViewModel() {

    private val _stateFlowScreenState = MutableStateFlow<ScreenState>(ScreenState.Loading)
    val stateFlowScreenState = _stateFlowScreenState.asStateFlow()

    init {
        findDevices()
    }

    fun findDevices() {
        _stateFlowScreenState.value = ScreenState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            val bondedDevices = getBondedDevicesUseCase()
            withContext(Dispatchers.Main) {
                if (bondedDevices == null) {
                    _stateFlowScreenState.value = ScreenState.Error
                }
                else {
                    _stateFlowScreenState.value = ScreenState.Success(bondedDevices)
                }
            }
        }
    }

    sealed class ScreenState {
        data object Loading : ScreenState()
        data object Error : ScreenState()
        data class Success(val bondedDevices: List<BluetoothDeviceModel>) : ScreenState()
    }
}

