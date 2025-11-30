package com.example.amphibiansapp


import com.example.amphibiansapp.data.AmphibianRepository
import com.example.amphibiansapp.data.DefaultAmphibianRepository
import com.example.amphibiansapp.network.AmphibianApi
import com.example.amphibiansapp.network.AmphibianApiService

interface AppContainer {
    val amphibianRepository: AmphibianRepository
}

class DefaultAppContainer : AppContainer {
    private val amphibianApiService: AmphibianApiService by lazy {
        AmphibianApi.retrofitService
    }

    override val amphibianRepository: AmphibianRepository by lazy {
        DefaultAmphibianRepository(amphibianApiService)
    }
}