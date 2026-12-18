package com.practicum.playlist_maker_android.ui.main

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android.ui.theme.BlueColor
import com.practicum.playlist_maker_android.ui.theme.ChevronColor
import com.practicum.playlist_maker_android.ui.theme.TextColor
import com.practicum.playlist_maker_android.R

@Composable
fun MainScreen(
    navigateToSearch: () -> Unit = {},
    navigateToSettings: () -> Unit = {},
    navigateToPlaylists: () -> Unit = {},
    navigateToFavorites: () -> Unit = {},
    ) {
    val context = LocalContext.current

    val items = listOf(
        MenuItem("Поиск", Icons.Default.Search),
        MenuItem("Плейлисты", Icons.AutoMirrored.Filled.QueueMusic),
        MenuItem("Избранное", Icons.Default.FavoriteBorder),
        MenuItem("Настройки", Icons.Default.Settings),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueColor),
    ) {
        Text(
            text = stringResource(R.string.app_title),
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,   // вместо fontSize + fontWeight
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp),
        )

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.White,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                items.forEach { item ->
                    MenuRow(item = item) {
                        when (item.title) {
                            "Поиск" -> navigateToSearch()
                            "Настройки" -> navigateToSettings()
                            "Плейлисты" -> navigateToPlaylists()
                            "Избранное" -> navigateToFavorites()
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuRow(item: MenuItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = null,
            tint = TextColor,
            modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = item.title,
            color = TextColor,
            style = MaterialTheme.typography.bodyLarge,    // вместо fontSize
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = ChevronColor,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MainScreenPreview() {
    MaterialTheme {
        MainScreen()
    }
}