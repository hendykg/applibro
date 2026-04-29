package com.example.applibros

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.testing.TestNavHostController
import com.example.applibros.ui.NavGraph
import com.example.applibros.ui.book.BooksViewModel
import com.example.applibros.ui.book.GenresViewModel
import org.junit.Rule
import org.junit.Test

class NavGraphTest(mock: (Class<BooksViewModel?>) -> BooksViewModel) {
    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var navController: TestNavHostController
    private val booksViewModel: BooksViewModel = mock(BooksViewModel::class.java)

    private fun mock(p1: Class<BooksViewModel>): BooksViewModel {
        TODO("Not yet implemented")
    }

    private val genresViewModel: BooksViewModel = mock(GenresViewModel::class.java)

    private fun mock(p1: Class<GenresViewModel>): BooksViewModel {
        TODO("Not yet implemented")
    }

    @Test
    fun navHost_startDestination_isSplash() {
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current)

            NavGraph(
                nav = navController,
                booksViewModel = booksViewModel,
                genresViewModel = genresViewModel
            )
        }

        composeTestRule
            .onNodeWithText("Mi Biblioteca")
            .assertExists()
    }
}