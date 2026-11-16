package com.practicum.playlist_maker_android.data.network

import com.practicum.playlist_maker_android.data.NetworkClient
import com.practicum.playlist_maker_android.data.dto.BaseResponse
import com.practicum.playlist_maker_android.data.dto.TrackSearchResponse
import com.practicum.playlist_maker_android.data.dto.TracksSearchRequest

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {

        if (dto is TracksSearchRequest && dto.expression.equals("error", ignoreCase = true)) {
            return BaseResponse().apply { resultCode = 500 }
        }

        return TrackSearchResponse(emptyList()).apply {
            resultCode = 200
        }
    }
}