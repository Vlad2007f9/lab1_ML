package com.example.nesterenko.lab_1ml.data

import com.example.nesterenko.lab_1ml.data.local.BookDao
import com.example.nesterenko.lab_1ml.data.remote.BookApiService
import com.example.nesterenko.lab_1ml.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import okio.IOException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
class BookRepository(
    private val bookDao: BookDao,
    private val bookApiService: BookApiService
) {
    fun observeBooks(): Flow<List<Book>> =
        bookDao
            .observeAll()
            .map {entities ->

                entities.map {
                    it.toBook()
                }
            }
    suspend fun addBook(
        book:Book
    ) {
        bookDao.insert(
            book.toEntity()
        )
    }

    suspend fun updateBook(
        book: Book
    ) {
        bookDao.update(
            book.toEntity()
        )
    }

    suspend fun refreshBooks(): RefreshResult {
        return try {
            val response = bookApiService.getBooks()
            val entities = response.results.map { it.toBook().toEntity() }
            bookDao.upsertAll(entities)

            RefreshResult(isSuccess = true)
        } catch(e: IOException) {
            RefreshResult(isSuccess = false, errorMessage = "Не вдалося підключитися до сервера")
        } catch(e: HttpException) {
            RefreshResult(isSuccess = false, errorMessage = "Сервер повернув помилку ${e.code()}")
        } catch (e: SerializationException) {
            RefreshResult(isSuccess = false, errorMessage = "Некоректна відповідь сервера")
        }

    }

}