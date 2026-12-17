package com.practicum.playlist_maker_android.ui.playlists

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android.R
import com.practicum.playlist_maker_android.ui.components.ScreenHeader
import com.practicum.playlist_maker_android.ui.view_model.PlaylistsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NewPlaylistScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    val viewModel: PlaylistsViewModel = koinViewModel()
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    // Менеджер фокуса (нужен для управления клавиатурой)
    val focusManager = LocalFocusManager.current

    val blueColor = Color(0xFF3772E7)
    val grayColor = Color(0xFFB5B5B5)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        ScreenHeader(
            title = "Новый плейлист",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Заглушка для обложки
        Image(
            painter = painterResource(id = R.drawable.ic_placeholder),
            contentDescription = "Обложка плейлиста",
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Поле "Название"
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Название*") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(4.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = blueColor,
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = blueColor,
                focusedLabelColor = blueColor,
                unfocusedLabelColor = Color.Gray
            ),
            // НАСТРОЙКА КЛАВИАТУРЫ ДЛЯ НАЗВАНИЯ
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next // Кнопка "Далее" на клавиатуре
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) } // Переводим фокус вниз на описание
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Поле "Описание"
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Описание") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true, // Судя по макету, поле однострочное
            shape = RoundedCornerShape(4.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = blueColor,
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = blueColor,
                focusedLabelColor = blueColor,
                unfocusedLabelColor = Color.Gray
            ),
            // НАСТРОЙКА КЛАВИАТУРЫ ДЛЯ ОПИСАНИЯ
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done // Кнопка "Готово" на клавиатуре
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus() // Закрываем клавиатуру
                }
            )
        )

        Spacer(modifier = Modifier.weight(1f))

        // Кнопка "Создать"
        Button(
            onClick = {
                if (name.isNotBlank()) {
                    viewModel.createNewPlaylist(name, description)
                    onSaveClick()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(bottom = 16.dp),
            enabled = name.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                containerColor = blueColor,
                contentColor = Color.White,
                disabledContainerColor = grayColor,
                disabledContentColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Создать",
                style = MaterialTheme.typography.titleMedium // 16sp Medium
            )
        }
    }
}