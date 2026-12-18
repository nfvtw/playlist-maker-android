package com.practicum.playlist_maker_android.ui.search

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android.domain.model.Track
import com.practicum.playlist_maker_android.R

@Composable
fun DetailsScreen(track: Track) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(stringResource(R.string.details_title), fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(stringResource(R.string.track_name_format, track.trackName), fontSize = 18.sp)
        Text(stringResource(R.string.artist_name_format, track.artistName), fontSize = 16.sp)
        Text(stringResource(R.string.time_format, track.trackTime), fontSize = 16.sp)
    }
}