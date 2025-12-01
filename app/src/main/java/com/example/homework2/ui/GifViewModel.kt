package com.example.homework2.ui


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.homework2.data.model.GiphyRepository

class GifViewModel(
    private val repository: GiphyRepository
) : ViewModel() {

    /**
     * Поток данных с пагинацией, кешированный в рамках жизненного цикла ViewModel.
     * Автоматически сохраняется при повороте экрана!
     */
    val gifs = Pager(
        config = PagingConfig(
            pageSize = 25,           // сколько загружать за раз
            enablePlaceholders = false // не показывать заглушки для не загруженных элементов
        ),
        pagingSourceFactory = { repository.getGifsPagingSource() }
    ).flow.cachedIn(viewModelScope)
}