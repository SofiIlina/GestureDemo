package com.example.gesturedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.gesturedemo.ui.theme.GestureDemoTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestureDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    ScrollModifiers(modifier)
}

@Composable
fun ScrollModifiers(modifier: Modifier = Modifier) {

    // Загружаем изображение из ресурсов (R.drawable.vacation)
    val image = ImageBitmap.imageResource(id = R.drawable.vacation)

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center, // Вертикально по центру
        horizontalAlignment = Alignment.CenterHorizontally // Горизонтально по центру
    ) {

        // Контейнер с двойной прокруткой (горизонтальной и вертикальной)
        Box(
            modifier = modifier
                .size(150.dp) // Фиксированный размер контейнера 150x150 dp
                // Вертикальная прокрутка (скролл вверх-вниз)
                .verticalScroll(rememberScrollState())
                // Горизонтальная прокрутка (скролл влево-вправо)
                .horizontalScroll(rememberScrollState()), contentAlignment = Alignment.Center
        )
        {
            // Холст для рисования изображения

            Canvas(
                modifier = Modifier
                    // Размер холста больше чем контейнер (360x270 dp)
                    .size(360.dp, 270.dp)
            )
            {
                // Рисуем изображение на холсте
                drawImage(
                    image = image, // Загруженное изображение
                    // Начальная позиция изображения (левый верхний угол)
                    topLeft = Offset(
                        x = 0f, // По горизонтали от левого края
                        y = 0f  // По вертикали от верхнего края
                    ),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GestureDemoTheme {


//        .clickable {}                    // Простой клик (тап) на элементе
//        .pointerInput(Unit) {}           // Расширенная обработка жестов (пальцы, мышь)
//        .draggable()                     // Перетаскивание элемента пальцем/мышью
//        .offset { IntOffset(xOffset.roundToInt(), 0) }  // Смещение элемента на заданные пиксели
        MainScreen()
    }
}