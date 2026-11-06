package com.practicum.playlist_maker_android.ui.search

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android.domain.model.Track

@Composable
fun DetailsScreen(track: Track) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Экран деталей", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Название: ${track.trackName}", fontSize = 18.sp)
        Text("Исполнитель: ${track.artistName}", fontSize = 16.sp)
        Text("Время: ${track.trackTime}", fontSize = 16.sp)
    }
}