package com.practicum.playlist_maker_android.data.network

interface NetworkClient {
    suspend fun doRequest(dto: Any): BaseResponse
}