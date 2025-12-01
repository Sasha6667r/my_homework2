package com.example.homework2.ui



import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.example.homework2.data.model.GifItem
import com.example.homework2.ui.components.GifCard

@Composable
fun GifGrid(
    gifs: LazyPagingItems<GifItem>,
    onGifClick: (Int) -> Unit
) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2), // 2 колонки
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp),
        verticalItemSpacing = 8.dp,
        contentPadding = PaddingValues(8.dp),
        modifier = Modifier.padding(bottom = 16.dp) // место для индикатора загрузки
    ) {
        items(
            count = gifs.itemCount,
            key = { index -> gifs[index]?.id ?: index.toString() }
        ) { index ->
            gifs[index]?.let { gif ->
                GifCard(
                    gif = gif,
                    onClick={onGifClick(index)}

                )
            }
        }

        // Индикатор загрузки следующей страницы
        if (gifs.loadState.append is LoadState.Loading) {
            item {
                androidx.compose.material3.CircularProgressIndicator(
                    modifier = androidx.compose.ui.Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }
    }
}