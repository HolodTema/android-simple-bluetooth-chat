package com.example.simplebluetoothchat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.BluetoothDeviceModel
import com.example.domain.usecase.GetSelfBluetoothDeviceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ListenForConnectionViewModel @Inject constructor(
    private val getSelfBluetoothDeviceUseCase: GetSelfBluetoothDeviceUseCase
) : ViewModel() {

    private val _stateFlowScreenState = MutableStateFlow<ScreenState>(ScreenState.Loading)
    val stateFlowScreenState = _stateFlowScreenState.asStateFlow()

    init {
        loadSelfBluetoothDeviceInfo()
    }

    fun loadSelfBluetoothDeviceInfo() {
        _stateFlowScreenState.value = ScreenState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            val selfDeviceModel = getSelfBluetoothDeviceUseCase()
            withContext(Dispatchers.Main) {
                if (selfDeviceModel == null) {
                    _stateFlowScreenState.value = ScreenState.Error
                }
                else {
                    _stateFlowScreenState.value = ScreenState.Success(selfDeviceModel)
                }
            }
        }
    }

    sealed class ScreenState {
        data object Loading : ScreenState()
        data class Success(val selfDevice: BluetoothDeviceModel): ScreenState()

        data object Error : ScreenState()
    }
}

