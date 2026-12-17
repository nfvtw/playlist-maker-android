package com.practicum.playlist_maker_android.ui.playlists

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlist_maker_android.R
import com.practicum.playlist_maker_android.domain.model.Playlist
import com.practicum.playlist_maker_android.domain.model.Track
import com.practicum.playlist_maker_android.ui.components.ScreenHeader
import com.practicum.playlist_maker_android.ui.view_model.PlaylistDetailsViewModel
import com.practicum.playlist_maker_android.utils.getTracksCountText
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PlaylistDetailsScreen(
    playlistId: Long,
    onBackClick: () -> Unit,
    onTrackClick: (Track) -> Unit,
    onPlaylistDeleted: () -> Unit // Коллбэк, чтобы вернуться назад после удаления
) {
    val viewModel: PlaylistDetailsViewModel = koinViewModel()
    val playlist by viewModel.playlist.collectAsState()

    // Загружаем плейлист при старте
    LaunchedEffect(playlistId) {
        viewModel.loadPlaylist(playlistId)
    }

    var showMenu by remember { mutableStateOf(false) }

    // Если плейлист еще грузится или удален, показываем пустой экран
    if (playlist == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val currentPlaylist = playlist!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        ScreenHeader(
            title = "",
            onBackClick = onBackClick
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Блок с обложкой и информацией
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    // Обложка
                    AsyncImage(
                        model = currentPlaylist.coverImageUri,
                        contentDescription = null,
                        modifier = Modifier
                            .size(200.dp)
                            .align(Alignment.CenterHorizontally)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(id = R.drawable.ic_placeholder),
                        error = painterResource(id = R.drawable.ic_placeholder)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Название и меню
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = currentPlaylist.name,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        // Меню с тремя точками
                        Box {
                            IconButton(onClick = { showMenu = true }) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert,
                                    contentDescription = "Меню",
                                    tint = Color.Black
                                )
                            }
                            DropdownMenu(
                                expanded = showMenu,
                                onDismissRequest = { showMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Удалить плейлист") },
                                    onClick = {
                                        showMenu = false
                                        viewModel.deletePlaylist(currentPlaylist.id)
                                        onPlaylistDeleted() // Возвращаемся назад
                                    }
                                )
                            }
                        }
                    }

                    // Описание (или год)
                    if (currentPlaylist.description.isNotBlank()) {
                        Text(
                            text = currentPlaylist.name,
                            style = MaterialTheme.typography.titleLarge, // 22sp Medium
                        )
                    }

                    // Статистика (треки и время)
                    // Пока время не считаем (так как нет логики), просто выведем кол-во
                    Text(
                        text = "0 минут • ${getTracksCountText(currentPlaylist.tracks.size)}", // <-- Заменили
                        fontSize = 14.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Список треков в плейлисте
            if (currentPlaylist.tracks.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("В плейлисте пока нет треков", color = Color.Gray)
                    }
                }
            } else {
                items(currentPlaylist.tracks.size) { index ->
                    val track = currentPlaylist.tracks[index]
                    PlaylistTrackItem(track = track, onClick = { onTrackClick(track) })
                }
            }
        }
    }
}

// Компонент для отображения трека (упрощенная копия того, что на экране поиска)
@Composable
fun PlaylistTrackItem(track: Track, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = track.image,
            contentDescription = null,
            modifier = Modifier.size(45.dp).clip(RoundedCornerShape(4.dp)),
            contentScale = ContentScale.Crop,
            error = painterResource(id = android.R.drawable.ic_menu_gallery),
            placeholder = painterResource(id = android.R.drawable.ic_menu_gallery)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = track.trackName,
                style = MaterialTheme.typography.bodyLarge, // 16sp Regular
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${track.artistName} • ${track.trackTime}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = Color.Gray
        )
    }
}