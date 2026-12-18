package com.practicum.playlist_maker_android.data.dto

import com.google.gson.annotations.SerializedName
import com.practicum.playlist_maker_android.domain.model.Track
import java.text.SimpleDateFormat
import java.util.Locale

data class TrackDto(
    @SerializedName("trackId")
    val id: Long? = null,
    val trackName: String? = null,
    val artistName: String? = null,
    val trackTimeMillis: Long? = null,
    val previewUrl: String? = null,
    @SerializedName("artworkUrl100")
    val image: String? = null
)

fun TrackDto.toTrack(): Track {
    val formattedTime = trackTimeMillis?.let {
        SimpleDateFormat("mm:ss", Locale.getDefault()).format(it)
    } ?: "00:00"

    return Track(
        id = id ?: 0L,
        trackName = trackName.orEmpty(),
        artistName = artistName.orEmpty(),
        trackTime = formattedTime,
        image = image.orEmpty(),
        favorite = false
    )
}