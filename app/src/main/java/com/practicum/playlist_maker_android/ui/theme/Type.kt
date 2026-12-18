package com.practicum.playlist_maker_android.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android.R

// Семейство шрифтов
val YsDisplayFamily = FontFamily(
    Font(R.font.ys_display_regular, FontWeight.Normal),
    Font(R.font.ys_display_bold, FontWeight.Bold)
)

val Typography = Typography(
    titleLarge = TextStyle(
        fontFamily = YsDisplayFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
    ),
    // Кнопки вроде "Создать" (16sp, Medium)
    titleMedium = TextStyle(
        fontFamily = YsDisplayFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = YsDisplayFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = YsDisplayFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
    )
)