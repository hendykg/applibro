package com.example.applibros.data.models

import com.google.gson.annotations.SerializedName

data class Genero(
    @SerializedName("id") // Asegura la conexión con el JSON de la API
    val id: Int = 0,

    @SerializedName("nombre")
    val nombre: String
)