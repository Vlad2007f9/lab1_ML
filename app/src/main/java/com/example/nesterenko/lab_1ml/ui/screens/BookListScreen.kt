package com.example.nesterenko.lab_1ml.ui.screens
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import com.example.nesterenko.lab_1ml.model.Book
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import  com.example.nesterenko.lab_1ml.ui.components.BackgroundWorkDemo
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListScreen(
    books: List<Book>,
    onBookClick: (Int) -> Unit,
    onAddBook: () -> Unit,
    isLoading: Boolean,
    errorMessage: String?,
    onRefresh: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Мої книги")
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddBook
            ) {
                Text("+")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            BackgroundWorkDemo(modifier = Modifier.fillMaxWidth())

            Button(
                onClick = onRefresh,
                enabled = !isLoading,
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Оновити з мережі")
            }

            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            if (errorMessage != null) {

                Text(
                    text = errorMessage,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                TextButton(
                    onClick = onRefresh,
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text("Спробувати ще раз")
                }
            }

            BookList(
                books = books,
                onBookClick = onBookClick,

            )
        }
    }
}
