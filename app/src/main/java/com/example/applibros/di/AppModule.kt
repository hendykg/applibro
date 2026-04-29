package com.example.applibros.di

import com.example.applibros.data.api.RetrofitClient
import com.example.applibros.data.respository.BookRepository

object AppModule {
    val bookRepository: BookRepository by lazy {
        BookRepository(RetrofitClient.instance)
    }
}