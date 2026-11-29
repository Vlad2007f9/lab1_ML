package com.example.nesterenko.lab_1ml.data.remote

import com.example.nesterenko.lab_1ml.data.remote.dto.BookResponseDto
import retrofit2.http.GET

interface BookApiService {
    @GET("books/")
    suspend fun getBooks(): BookResponseDto
}
