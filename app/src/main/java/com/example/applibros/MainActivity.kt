package com.example.applibros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.applibros.ui.NavGraph
import com.example.applibros.ui.book.BooksViewModel
import com.example.applibros.ui.book.GenresViewModel
import com.example.applibros.di.AppModule

@Suppress("UNCHECKED_CAST")
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repo = AppModule.bookRepository
                return when {
                    modelClass.isAssignableFrom(BooksViewModel::class.java) -> BooksViewModel(repo) as T
                    modelClass.isAssignableFrom(GenresViewModel::class.java) -> GenresViewModel(repo) as T
                    else -> throw IllegalArgumentException("ViewModel desconocido")
                }
            }
        }

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val nav = rememberNavController()
                    val booksVM: BooksViewModel = viewModel(factory = factory)
                    val genresVM: GenresViewModel = viewModel(factory = factory)

                    NavGraph(nav = nav, booksViewModel = booksVM, genresViewModel = genresVM)
                }
            }
        }
    }
}