package com.practicum.playlist_maker_android.utils

fun getTracksCountText(count: Int): String {
    val lastDigit = count % 10
    val lastTwoDigits = count % 100

    val word = when {
        lastTwoDigits in 11..14 -> "треков"
        lastDigit == 1 -> "трек"
        lastDigit in 2..4 -> "трека"
        else -> "треков"
    }
    return "$count $word"
}