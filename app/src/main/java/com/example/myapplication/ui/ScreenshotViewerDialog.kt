package com.example.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.SubcomposeAsyncImage

/**
 * Полноэкранный просмотр снимков задачи.
 *
 * Открывается по нажатию на снимок в карточке.
 * Требования и чек-лист проверки: specs/screenshot-viewer.md
 *
 * @param images       список снимков (URL или ссылка на ресурс в виде строки)
 * @param initialIndex индекс снимка, по которому нажали в карточке
 * @param onDismiss    закрытие просмотра — возврат к карточке
 */
@Composable
fun ScreenshotViewerDialog(
    images: List<String>,
    initialIndex: Int,
    onDismiss: () -> Unit,
) {
    if (images.isEmpty()) return

    // Текущий снимок: не выходим за границы списка, если индекс неверный
    var index by remember { mutableIntStateOf(initialIndex.coerceIn(0, images.lastIndex)) }

    Dialog(
        onDismissRequest = onDismiss, // системная команда «Назад» тоже закрывает просмотр
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            // Снимок: целиком, с сохранением пропорций
            SubcomposeAsyncImage(
                model = images[index],
                contentDescription = "Снимок ${index + 1} из ${images.size}",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
                loading = {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White)
                    }
                },
                error = {
                    // Ошибка загрузки: сообщение и возможность закрыть просмотр
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Не удалось загрузить снимок",
                            color = Color.White
                        )
                    }
                }
            )

            // Верхняя панель: счётчик и кнопка закрыть
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${index + 1} из ${images.size}",
                    color = Color.White
                )
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Закрыть",
                        tint = Color.White
                    )
                }
            }

            // Нижняя панель: переключение снимков
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { if (index > 0) index-- },
                    enabled = index > 0 // на первом снимке назад нельзя
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    Text(" Предыдущий")
                }
                Button(
                    onClick = { if (index < images.lastIndex) index++ },
                    enabled = index < images.lastIndex // на последнем вперед нельзя
                ) {
                    Text("Следующий ")
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }
        }
    }
}
