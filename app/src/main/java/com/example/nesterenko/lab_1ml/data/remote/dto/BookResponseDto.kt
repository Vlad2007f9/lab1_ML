package com.example.nesterenko.lab_1ml.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class BookResponseDto(
    val results: List<BookDto>
)