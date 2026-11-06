package com.practicum.playlist_maker_android.data.network

import com.practicum.playlist_maker_android.data.NetworkClient
import com.practicum.playlist_maker_android.data.dto.BaseResponse
import com.practicum.playlist_maker_android.data.dto.TrackSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(emptyList()).apply {
            resultCode = 200
        }
    }
}