package com.practicum.playlist_maker_android.data.dto

import com.practicum.playlist_maker_android.data.network.BaseResponse

class TracksSearchResponse(
    val resultCount: Int? = null,
    val results: List<TrackDto>? = null
) : BaseResponse()