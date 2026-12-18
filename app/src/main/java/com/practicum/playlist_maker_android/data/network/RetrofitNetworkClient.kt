package com.practicum.playlist_maker_android.data.network

import android.util.Log
import com.practicum.playlist_maker_android.data.dto.TracksSearchRequest
import java.io.IOException

class RetrofitNetworkClient(
    private val api: ITunesApiService
) : NetworkClient {

    override suspend fun doRequest(dto: Any): BaseResponse {
        val response = try {
            when (dto) {
                is TracksSearchRequest -> api.searchTracks(
                    query = dto.expression,
                    media = "music",
                    entity = "song",
                    limit = 50
                ).apply { resultCode = 200 }

                else -> BaseResponse().apply {
                    resultCode = 400
                    errorMessage = "Invalid request type: expected TracksSearchRequest"
                }
            }
        } catch (e: IOException) {
            BaseResponse().apply {
                resultCode = -1
                errorMessage = "Network error: ${e.message ?: "Unknown IO error"}"
            }
        } catch (e: Exception) {
            BaseResponse().apply {
                resultCode = -2
                errorMessage = "Unexpected error: ${e.message ?: "Unknown error"}"
            }
        }

        Log.d("NETWORK", "doRequest resultCode=${response.resultCode}, error=${response.errorMessage}")
        return response
    }
}