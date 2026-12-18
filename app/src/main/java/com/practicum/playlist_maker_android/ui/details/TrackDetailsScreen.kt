package com.practicum.playlist_maker_android.ui.details

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlist_maker_android.R
import com.practicum.playlist_maker_android.domain.model.Track
import com.practicum.playlist_maker_android.ui.view_model.TrackDetailsViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackDetailsScreen(
    track: Track,
    onBackClick: () -> Unit
) {
    val viewModel: TrackDetailsViewModel = koinViewModel()
    val isFavorite by viewModel.isFavorite.collectAsState()
    val playlists by viewModel.playlists.collectAsState()
    var showBottomSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.init(track)
    }

    val grayBackground = Color(0xFFB5B5B5)
    val whiteIcon = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Кнопка "Назад"
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Назад",
                tint = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Обложка альбома — уменьшенная и отцентрированная
        AsyncImage(
            model = track.image,
            contentDescription = null,
            modifier = Modifier
                .size(200.dp) // <-- Уменьшили размер
                .align(Alignment.CenterHorizontally) // <-- Отцентрировали
                .clip(RoundedCornerShape(8.dp)), // Рамку убрали, оставили только скругление
            contentScale = ContentScale.Crop,
            placeholder = painterResource(id = R.drawable.ic_placeholder),
            error = painterResource(id = R.drawable.ic_placeholder)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Название и исполнитель
        Text(
            text = track.trackName,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = track.artistName,
            fontSize = 16.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(32.dp)) // Чуть увеличил отступ перед кнопками для красоты

        // Кнопки действий
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Кнопка "Добавить в плейлист"
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(grayBackground)
                    .clickable { showBottomSheet = true },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_add_to_playlist),
                    contentDescription = "Добавить в плейлист",
                    tint = whiteIcon
                )
            }

            // Кнопка "Избранное"
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(grayBackground)
                    .clickable { viewModel.toggleFavorite(track) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(
                        id = if (isFavorite) R.drawable.ic_favorite_filled else R.drawable.ic_favorite_empty
                    ),
                    contentDescription = "Избранное",
                    tint = if (isFavorite) Color.Red else whiteIcon
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Длительность
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Длительность", fontSize = 16.sp, color = Color.Gray)
            Text(text = track.trackTime, fontSize = 16.sp, color = Color.Black)
        }
    }

    // Всплывающая панель со списком плейлистов
    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            containerColor = Color.White // Белый фон как на макете
        ) {
            Text(
                text = "Добавить в плейлист",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center // По центру
            )
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp) // Отступы между элементами
            ) {
                items(playlists.size) { index ->
                    val playlist = playlists[index]
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.addTrackToPlaylist(track, playlist.id)
                                showBottomSheet = false
                            }
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Обложка плейлиста (используем плейсхолдер, так как обложек пока нет)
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

                        Column {
                            Text(
                                text = playlist.name,
                                fontSize = 16.sp,
                                color = Color.Black
                            )
                            Text(
                                text = "${playlist.tracks.size} треков",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}