package com.practicum.playlist_maker_android.ui.playlists

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlist_maker_android.R
import com.practicum.playlist_maker_android.domain.model.Playlist
import com.practicum.playlist_maker_android.ui.components.ScreenHeader
import com.practicum.playlist_maker_android.ui.view_model.PlaylistsViewModel
import com.practicum.playlist_maker_android.utils.getTracksCountText
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PlaylistsScreen(
    onBackClick: () -> Unit,
    onAddPlaylistClick: () -> Unit,
    onPlaylistClick: (Long) -> Unit
) {
    val viewModel: PlaylistsViewModel = koinViewModel()
    val playlists by viewModel.playlists.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            ScreenHeader(
                title = "Плейлисты",
                onBackClick = onBackClick
            )

            // Список плейлистов
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp) // Отступ снизу, чтобы FAB не перекрывал последний элемент
            ) {
                items(playlists.size) { index ->
                    PlaylistListItem(
                        playlist = playlists[index],
                        onClick = { onPlaylistClick(playlists[index].id) }
                    )
                    // Убрали HorizontalDivider, так как на макете его нет
                }
            }
        }

        // Плавающая кнопка (FAB) — серая с белым плюсом
        FloatingActionButton(
            modifier = Modifier
                .padding(32.dp)
                .align(Alignment.BottomEnd)
                .size(56.dp),
            onClick = onAddPlaylistClick,
            containerColor = Color(0xFFB5B5B5), // Светло-серый цвет
            contentColor = Color.White, // Белый плюс
            shape = CircleShape
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Создать плейлист"
            )
        }
    }
}

@Composable
fun PlaylistListItem(
    playlist: Playlist,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Обложка плейлиста (или плейсхолдер, если картинки нет)
        AsyncImage(
            model = playlist.coverImageUri,
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(4.dp)),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(id = R.drawable.ic_placeholder),
            error = painterResource(id = R.drawable.ic_placeholder)
        )
        Spacer(modifier = Modifier.width(12.dp))

        // Текст: название и количество треков
        Column {
            Text(
                text = playlist.name,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Black
            )
            Text(
                text = getTracksCountText(playlist.tracks.size),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }
    }
}