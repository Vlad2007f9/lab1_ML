package com.example.nesterenko.lab_1ml.data

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.nesterenko.lab_1ml.data.local.AppDatabase
import com.example.nesterenko.lab_1ml.data.remote.BookApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class AppContainer(
    context: Context
) {
    private val database =
        Room.databaseBuilder<AppDatabase>(
            context.applicationContext,
            "book_tracker.db"
        )
            .setDriver(
                AndroidSQLiteDriver()
            )
            .build()

    private val json = Json {
        ignoreUnknownKeys = true
    }
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL).addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    private val bookApiService: BookApiService = retrofit.create(BookApiService::class.java)

    companion object {
        private const val BASE_URL = "https://gutendex.com/"
    }
    val bookRepository =
        BookRepository(
            bookDao = database.bookDao(),
            bookApiService = bookApiService
        )

}













