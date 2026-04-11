package com.example.data.di

import com.example.data.repository.BluetoothRepositoryImpl
import com.example.data.repository.BluetoothScanRepositoryImpl
import com.example.domain.repository.BluetoothRepository
import com.example.domain.repository.BluetoothScanRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindBluetoothRepository(repository: BluetoothRepositoryImpl): BluetoothRepository

    @Binds
    abstract fun bindBluetoothScanRepository(repository: BluetoothScanRepositoryImpl): BluetoothScanRepository
}