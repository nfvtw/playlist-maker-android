package com.practicum.playlist_maker_android.data

import com.practicum.playlist_maker_android.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}