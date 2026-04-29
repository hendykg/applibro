package com.example.applibros.data.models

import com.google.gson.annotations.SerializedName

data class Libro(
    val id: Int = 0,

    @SerializedName("titulo")
    val name: String,

    @SerializedName("autor")
    val author: String,

    val ISBN: String,
    val editorial: String? = null,
    val imagen: String = "",
    val sinopsis: String? = null,
    val rating: Float? = null,

    val generoIds: List<Int> = emptyList()
)