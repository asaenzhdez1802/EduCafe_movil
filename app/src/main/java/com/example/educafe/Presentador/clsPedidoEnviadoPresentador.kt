package com.example.educafe.Presentador

import com.example.educafe.Modelo.SesionUsuario
import com.example.educafe.Modelo.clsApiError
import com.example.educafe.Modelo.clsCarrito
import com.example.educafe.Modelo.clsPedidosModelo
import com.example.educafe.Vista.PedidoEnviadoActivity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

// C4 · Pedido enviado: muestra los productos del pedido y permite cancelarlo.
class clsPedidoEnviadoPresentador(private val vista: PedidoEnviadoActivity) {

    private val modelo = clsPedidosModelo()
    private val alcance = CoroutineScope(Dispatchers.Main + SupervisorJob())
    private var cancelando = false

    fun puedeCancelar(idPedido: Int, estado: String, estadoPago: String): Boolean {
        return idPedido > 0 && (estado == "pendiente" || estado == "listo") && estadoPago == "por_cobrar"
    }

    fun cargarProductos(idPedido: Int) {
        if (idPedido <= 0) {
            vista.mostrarProductosNoDisponibles()
            return
        }
        alcance.launch {
            try {
                val respuesta = modelo.obtenerDetalle(idPedido)
                val detalle = respuesta.data
                if (respuesta.status == "success" && detalle != null) {
                    vista.mostrarProductos(detalle.productos)
                } else {
                    vista.mostrarProductosNoDisponibles()
                }
            } catch (e: Exception) {
                if (e is CancellationException) throw e

                vista.mostrarProductosNoDisponibles()
            }
        }
    }

    fun cancelar(idPedido: Int) {
        if (cancelando || idPedido <= 0) return
        if (!SesionUsuario.haySesion()) {
            sesionTerminada()
            return
        }
        cancelando = true
        vista.mostrarCancelando(true)
        alcance.launch {
            try {
                val respuesta = modelo.cancelarPedido(idPedido)
                if (respuesta.status == "success") {
                    vista.pedidoCancelado()
                } else {
                    vista.mostrarMensaje(respuesta.message)
                }
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                val error = clsApiError.leer(e)
                if (error.codigo == 401) sesionTerminada() else vista.mostrarMensaje(error.mensaje)
            } finally {
                cancelando = false
                vista.mostrarCancelando(false)
            }
        }
    }

    fun destruir() {
        alcance.cancel()
    }

    private fun sesionTerminada() {
        clsCarrito.vaciar()
        vista.sesionVencida()
    }
}
