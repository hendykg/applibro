package com.example.applibros.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import com.example.applibros.ui.book.BooksViewModel
import com.example.applibros.ui.book.GenresViewModel
import com.example.applibros.ui.screens.*

@Composable
fun NavGraph(nav: NavHostController, booksViewModel: BooksViewModel, genresViewModel: GenresViewModel) {
    NavHost(navController = nav, startDestination = "splash") {
        composable("splash") {
            SplashScreen {
                booksViewModel.cargarLibros()
                genresViewModel.cargarGeneros()
                nav.navigate("books_list") { popUpTo("splash") { inclusive = true } }
            }
        }

        composable("books_list") {
            BooksListScreen(
                booksViewModel = booksViewModel,
                onBookClick = { id -> nav.navigate("book_detail/$id") },
                onCrearLibro = { nav.navigate("create_book") }
            )
        }

        composable("book_detail/{bookId}", arguments = listOf(navArgument("bookId") { type = NavType.IntType })) { backStack ->
            val bookId = backStack.arguments?.getInt("bookId") ?: return@composable
            BookDetailScreen(
                booksViewModel = booksViewModel,
                bookId = bookId,
                onBack = { nav.popBackStack() },
                onEdit = { nav.navigate("edit_book/$bookId") },
                onDelete = { booksViewModel.eliminarLibro(bookId) { if (it) nav.popBackStack() } }
            )
        }

        composable("create_book") {
            CreateEditBookScreen(booksViewModel, genresViewModel, onBack = { nav.popBackStack() }, onSave = { nav.popBackStack() })
        }

        composable("edit_book/{bookId}", arguments = listOf(navArgument("bookId") { type = NavType.IntType })) { backStack ->
            val bookId = backStack.arguments?.getInt("bookId") ?: return@composable
            CreateEditBookScreen(booksViewModel, genresViewModel, bookId, onBack = { nav.popBackStack() }, onSave = { nav.popBackStack() })
        }

        composable("genres_list") {
            GenresListScreen(genresViewModel, onCrearGenero = { nav.navigate("create_genre") })
        }

        composable("create_genre") {
            CreateGenreScreen(genresViewModel, onBack = { nav.popBackStack() })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BooksListScreen(booksViewModel: BooksViewModel, onBookClick: (Int) -> Unit, onCrearLibro: () -> Unit) {
    val libros by booksViewModel.libros.collectAsState()
    val loading by booksViewModel.loading.collectAsState()

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Mi Biblioteca") }) },
        floatingActionButton = { FloatingActionButton(onClick = onCrearLibro) { Text("+") } }
    ) { padding ->
        if (loading && libros.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(libros) { libro ->
                    ListItem(
                        headlineContent = { Text(libro.name) },
                        supportingContent = { Text(libro.author) },
                        leadingContent = { AsyncImage(model = libro.imagen, contentDescription = null, modifier = Modifier.size(50.dp)) },
                        modifier = Modifier.clickable { onBookClick(libro.id) }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun SplashScreen(onDataLoaded: () -> Unit) {
    LaunchedEffect(Unit) { onDataLoaded() }
    Box(Modifier.fillMaxSize(), Alignment.Center) { Text("Mi Biblioteca", style = MaterialTheme.typography.headlineLarge) }
}