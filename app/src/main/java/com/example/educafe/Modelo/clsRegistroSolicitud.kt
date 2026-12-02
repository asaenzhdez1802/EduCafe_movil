package com.example.educafe.Modelo

import kotlinx.serialization.Serializable

@Serializable
data class clsRegistroSolicitud(
    val nombre: String,
    val apellido_paterno: String,
    val apellido_materno: String,
    val usuario: String,
    val celular: String,
    val password: String,
    val confirmar_password: String,
    val calle: String,
    val numero_casa: String,
    val colonia: String,
    val ciudad: String,
    val estado: String
)
