package com.example.educafe.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataImagenesProducto(
    @SerialName("id_imagen")
    val idImagen: Int = 0,
    @SerialName("url_imagen")
    val urlImagen: String = ""
)
