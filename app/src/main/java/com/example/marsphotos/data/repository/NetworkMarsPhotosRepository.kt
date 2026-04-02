package com.example.marsphotos.data.repository

import com.example.marsphotos.network.MarsApiService
import com.example.marsphotos.network.MarsPhoto
import javax.inject.Inject

class NetworkMarsPhotosRepository @Inject constructor(
    private val marsApiService: MarsApiService
) : MarsPhotosRepository {
    override suspend fun getMarsPhotos(): List<MarsPhoto> = marsApiService.getPhotos()
}