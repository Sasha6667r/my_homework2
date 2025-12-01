package com.example.homework2.data.model

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homework2.data.model.GifItem
import com.example.homework2.data.model.GiphyGif

class GiphyRepository(
    private val api: GiphyApi,
    private val apiKey: String
) {
    fun getGifsPagingSource(): PagingSource<Int, GifItem> = object : PagingSource<Int, GifItem>() {

        override fun getRefreshKey(state: PagingState<Int, GifItem>): Int? {
            return null // упрощённый вариант
        }

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GifItem> {
            return try {
                val page = params.key ?: 0
                val response = api.getTrendingGifs(
                    apiKey = apiKey,
                    limit = params.loadSize,
                    offset = page * params.loadSize
                )

                LoadResult.Page(
                    data = response.data.map { gif: GiphyGif ->
                        GifItem(
                            id = gif.id,
                            imageUrl = gif.images.original.url,
                            title = gif.title
                        )
                    },
                    prevKey = if (page == 0) null else page - 1,
                    nextKey = if (response.data.isEmpty()) null else page + 1
                )
            } catch (e: Exception) {
                LoadResult.Error(e)
            }
        }
    }
}