package com.example.homework2

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.homework2.data.model.GifItem
import com.example.homework2.data.model.GiphyApi
import com.example.homework2.data.model.GiphyRepository
import com.example.homework2.ui.GifGrid
import com.example.homework2.ui.GifViewModel
import com.example.homework2.ui.NotificationHelper
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class MainActivity : ComponentActivity() {


    private val GIPHY_API_KEY = "aKpLyXy8qmdRYFUirJdsDLzJP6dBUnah"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NotificationHelper.createNotificationChannel(this)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
            }
        }

        // Настройка Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.giphy.com/") // ← Обязательно с "/"
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(GiphyApi::class.java)
        val repository = GiphyRepository(api, GIPHY_API_KEY)

        setContent {
            GifApp(repository = repository)
        }
    }
}

@Composable
fun GifApp(repository: GiphyRepository) {
    val viewModel: GifViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return GifViewModel(repository) as T
            }
        }
    ) // как раньше
    val gifs = viewModel.gifs.collectAsLazyPagingItems()
    val context = LocalContext.current

    // Создаём канал уведомлений при первом запуске
    androidx.compose.runtime.DisposableEffect(Unit) {
        NotificationHelper.createNotificationChannel(context)
        onDispose { }
    }

    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            GifScreen(
                gifs = gifs,
                onGifClick = { index ->
                    NotificationHelper.showGifNotification(context, index)
                }
            )
        }
    }
}

@Composable
fun GifScreen(
    gifs: LazyPagingItems<GifItem>,
    onGifClick: (Int) -> Unit
) {
    // Обработка состояний: загрузка, ошибка, контент
    when {
        gifs.loadState.refresh is LoadState.Loading -> {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                androidx.compose.material3.CircularProgressIndicator()
                androidx.compose.material3.Text(
                    text = "Загрузка GIF...",
                    modifier = Modifier.padding(top = 64.dp)
                )
            }
        }
        gifs.loadState.refresh is LoadState.Error -> {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                androidx.compose.material3.Text("Ошибка загрузки")
                androidx.compose.material3.Button(
                    onClick = { gifs.retry() },
                    modifier = Modifier.padding(top = 48.dp)
                ) {
                    androidx.compose.material3.Text("Повторить")
                }
            }
        }
        else -> {
            GifGrid(gifs = gifs, onGifClick = onGifClick)
        }
    }
}