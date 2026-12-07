package com.example.educafe.Presentador

import com.example.educafe.Modelo.SesionUsuario
import com.example.educafe.Modelo.clsCarrito
import com.example.educafe.Modelo.dataArticuloCarrito
import com.example.educafe.Vista.TuPedidoActivity


class clsTuPedidoPresentador(private val vista: TuPedidoActivity) {

    fun cargar() {
        val articulos = clsCarrito.obtenerArticulos()
        if (articulos.isEmpty()) {
            vista.mostrarVacio()
        } else {
            vista.mostrarArticulos(articulos, clsCarrito.totalPiezas(), clsCarrito.subtotal())
        }
    }

    fun aumentar(articulo: dataArticuloCarrito) {
        val error = clsCarrito.aumentar(articulo.idProducto)
        if (error != null) {
            vista.mostrarMensaje(error)
        }
        cargar()
    }

    fun disminuir(articulo: dataArticuloCarrito) {
        if (clsCarrito.disminuir(articulo.idProducto)) {
            cargar()
        }
    }

    fun continuar() {
        if (clsCarrito.estaVacio()) {
            vista.mostrarMensaje("Agrega al menos un producto para continuar")
            return
        }
        if (!SesionUsuario.haySesion()) {
            vista.irALoginParaPagar()
            return
        }
        vista.irAConfirmar()
    }


    fun seguirComprando() {
        vista.cerrar()
    }

    fun cancelarCarrito() {
        clsCarrito.vaciar()
        vista.cerrar()
    }
}
