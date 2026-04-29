package com.example.applibros.utils

import android.util.Patterns

object Validators {
    fun validateRequiredFields(vararg fields: Pair<String, String?>): List<String> {
        return fields.mapNotNull { (fieldName, value) ->
            if (value.isNullOrBlank()) "$fieldName es requerido" else null
        }
    }

    fun isValidIsbn(isbn: String): Boolean {
        val pattern = """^(?=(?:\D*\d){10}(?:(?:\D*\d){3})?$)[\d-]+$""".toRegex()
        return isbn.matches(pattern)
    }

    fun isValidUrl(url: String): Boolean {
        return Patterns.WEB_URL.matcher(url).matches()
    }

    fun isValidISBN(isbn: String): Boolean {
        val pattern = """^(?=(?:\D*\d){10}(?:(?:\D*\d){3})?$)[\d-]+$""".toRegex()
        return isbn.matches(pattern)
    }
}