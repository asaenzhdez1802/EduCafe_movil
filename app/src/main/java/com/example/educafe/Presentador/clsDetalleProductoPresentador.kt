package com.example.educafe.Presentador

import com.example.educafe.Modelo.clsMenuModelo
import com.example.educafe.Vista.DetalleProductoActivity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class clsDetalleProductoPresentador(private val vista: DetalleProductoActivity) {

    private val modelo = clsMenuModelo()
    private val alcance = CoroutineScope(Dispatchers.Main + SupervisorJob())

    fun cargarGaleria(idProducto: Int, imagenPrincipal: String?) {
        val respaldo = listOfNotNull(imagenPrincipal?.takeIf { it.isNotBlank() })

        alcance.launch {
            try {
                val respuesta = modelo.obtenerImagenesProducto(idProducto)
                val rutas = respuesta.data.orEmpty()
                    .map { it.urlImagen }
                    .filter { it.isNotBlank() }

                if (respuesta.status == "success" && rutas.isNotEmpty()) {
                    vista.mostrarImagenes(rutas)
                } else {
                    vista.mostrarImagenes(respaldo)
                }
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                vista.mostrarImagenes(respaldo)
            }
        }
    }

    fun destruir() {
        alcance.cancel()
    }
}
