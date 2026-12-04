package com.example.educafe.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class clsRegistroSolicitud(
    val nombre: String,
    val apellido_paterno: String,
    val apellido_materno: String,
    val correo: String,
    val codigo_postal: String,
    val usuario: String,
    val celular: String,
    val password: String,
    val confirmar_password: String,
    val calle: String,
    val numero_casa: String,
    val colonia: String,
    val ciudad: String,

    @SerialName("estado_direccion")
    val estado: String
)