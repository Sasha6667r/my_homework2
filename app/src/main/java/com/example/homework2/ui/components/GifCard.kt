package com.example.homework2.ui.components


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.homework2.data.model.GifItem

@Composable
fun GifCard(
    modifier: Modifier = Modifier,
    gif: GifItem,
    onClick: () -> Unit,

) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            //.height(240.dp) // фиксированная высота для начала (позже сделаем разную)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        AsyncImage(
            model = gif.imageUrl,
            contentDescription = gif.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop, // сохраняет пропорции, заполняя карточку
            placeholder = androidx.compose.ui.res.painterResource(id = android.R.drawable.ic_menu_gallery) // опционально
        )
    }
}