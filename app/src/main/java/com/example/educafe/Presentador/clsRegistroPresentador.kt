package com.example.educafe.Presentador

import com.example.educafe.Modelo.RetrofitClient
import com.example.educafe.Modelo.clsRegistroSolicitud
import com.example.educafe.Modelo.clsRegistroRespuesta
import com.example.educafe.Modelo.clsValidacionesAcceso
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

class clsRegistroPresentador(
    private val vista: VistaRegistro,
    private val alcance: CoroutineScope
) {


    interface VistaRegistro {
        fun mostrarCarga(cargando: Boolean)
        fun mostrarError(mensaje: String)
        fun registroCorrecto(datos: clsRegistroRespuesta)
    }


    private val validaciones = clsValidacionesAcceso()
    private var registrando = false


    fun registrarCliente(
        nombre: String,
        apellidoPaterno: String,
        apellidoMaterno: String,
        correo: String,
        codigoPostal: String,
        usuario: String,
        celular: String,
        password: String,
        confirmarPassword: String,
        calle: String,
        numeroCasa: String,
        colonia: String,
        ciudad: String,
        estado: String
    ) {


        if (registrando) return

        val correoLimpio = correo.trim()
        val codigoPostalLimpio = codigoPostal.trim()

        if (correoLimpio.length > 120 ||
            !android.util.Patterns.EMAIL_ADDRESS.matcher(correoLimpio).matches()
        ) {
            vista.mostrarError("Ingresa un correo electrónico válido")
            return
        }

        if (!codigoPostalLimpio.matches(Regex("[0-9]{5}"))) {
            vista.mostrarError("El código postal debe tener 5 dígitos")
            return
        }

        if (apellidoPaterno.isBlank()) {
            vista.mostrarError("Ingresa tu apellido paterno")
            return
        }


        val nombreLimpio = nombre.trim()
        val usuarioLimpio = usuario.trim().lowercase()
        val celularLimpio = celular.trim()

        val calleLimpia = calle.trim()
        val numeroCasaLimpio = numeroCasa.trim()
        val coloniaLimpia = colonia.trim()
        val ciudadLimpia = ciudad.trim()
        val estadoLimpio = estado.trim()


        if (calleLimpia.isBlank()) {
            vista.mostrarError("Ingresa tu calle")
            return
        }

        if (numeroCasaLimpio.isBlank()) {
            vista.mostrarError(
                "Ingresa el número de casa o S/N"
            )
            return
        }

        if (coloniaLimpia.isBlank()) {
            vista.mostrarError("Ingresa tu colonia")
            return
        }

        if (ciudadLimpia.isBlank()) {
            vista.mostrarError("Ingresa tu ciudad")
            return
        }

        if (estadoLimpio.isBlank()) {
            vista.mostrarError("Ingresa tu estado")
            return
        }


        val error = validaciones.validarRegistro(
            nombreLimpio,
            usuarioLimpio,
            celularLimpio,
            password,
            confirmarPassword
        )

        if (error.isNotEmpty()) {
            vista.mostrarError(error)
            return
        }

        registrando = true
        vista.mostrarCarga(true)

        alcance.launch {

            try {


                val solicitud = clsRegistroSolicitud(
                    nombre = nombreLimpio,
                    apellido_paterno = apellidoPaterno.trim(),
                    apellido_materno = apellidoMaterno.trim(),
                    correo = correoLimpio,
                    codigo_postal = codigoPostalLimpio,
                    usuario = usuarioLimpio,
                    celular = celularLimpio,
                    password = password,
                    confirmar_password = confirmarPassword,
                    calle = calleLimpia,
                    numero_casa = numeroCasaLimpio,
                    colonia = coloniaLimpia,
                    ciudad = ciudadLimpia,
                    estado = estadoLimpio
                )


                val respuesta =
                    RetrofitClient.apiService.registrarCliente(
                        solicitud
                    )


                if (
                    respuesta.status == "success" &&
                    respuesta.data != null
                ) {

                    vista.registroCorrecto(respuesta.data)

                } else {

                    vista.mostrarError(
                        respuesta.message.ifBlank {
                            "No se pudo crear la cuenta"
                        }
                    )
                }

            } catch (e: HttpException) {


                val mensajeServidor = try {

                    val cuerpo = e.response()
                        ?.errorBody()
                        ?.string()

                    if (cuerpo.isNullOrBlank()) {
                        ""
                    } else {
                        JSONObject(cuerpo)
                            .optString("message", "")
                    }

                } catch (error: Exception) {
                    ""
                }

                vista.mostrarError(
                    mensajeServidor.ifBlank {
                        "Error del servidor (${e.code()})"
                    }
                )

            } catch (e: IOException) {

                vista.mostrarError(
                    "No hay conexión con el servidor. Revisa tu internet."
                )

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                vista.mostrarError(
                    "Ocurrió un problema al crear la cuenta"
                )

            } finally {

                registrando = false
                vista.mostrarCarga(false)
            }
        }
    }
}
