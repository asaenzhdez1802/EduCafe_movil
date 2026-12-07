package com.example.educafe.Vista

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.educafe.Modelo.clsFormato
import com.example.educafe.Modelo.dataProductoDetalle
import com.example.educafe.Presentador.clsPedidoEnviadoPresentador
import com.example.educafe.R


class PedidoEnviadoActivity : AppCompatActivity() {

    companion object {
        const val ID_PEDIDO = "ID_PEDIDO"
        const val FOLIO = "FOLIO"
        const val CODIGO = "CODIGO"
        const val TOTAL = "TOTAL"
        const val FECHA_VENCE = "FECHA_VENCE"
        const val ESTADO = "ESTADO"
        const val ESTADO_PAGO = "ESTADO_PAGO"
        // true cuando se abrió desde una tarjeta de C5
        const val DESDE_MIS_PEDIDOS = "DESDE_MIS_PEDIDOS"
    }

    private lateinit var txtAvisoPago: TextView
    private lateinit var txtCodigo: TextView
    private lateinit var txtFolio: TextView
    private lateinit var txtEstadoPedido: TextView
    private lateinit var txtTotalPagar: TextView
    private lateinit var btnListo: Button
    private lateinit var txtProductos: TextView
    private lateinit var btnCancelarPedido: Button
    private lateinit var presentador: clsPedidoEnviadoPresentador
    private var idPedido = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pedido_enviado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtAvisoPago = findViewById(R.id.txtAvisoPago)
        txtCodigo = findViewById(R.id.txtCodigo)
        txtFolio = findViewById(R.id.txtFolio)
        txtEstadoPedido = findViewById(R.id.txtEstadoPedido)
        txtTotalPagar = findViewById(R.id.txtTotalPagar)
        btnListo = findViewById(R.id.btnListo)
        txtProductos = findViewById(R.id.txtProductos)
        btnCancelarPedido = findViewById(R.id.btnCancelarPedido)
        presentador = clsPedidoEnviadoPresentador(this)

        idPedido = intent.getIntExtra(ID_PEDIDO, 0)

        val folio = intent.getStringExtra(FOLIO) ?: ""
        val codigo = intent.getStringExtra(CODIGO) ?: ""
        val total = intent.getDoubleExtra(TOTAL, 0.0)
        val fechaVence = intent.getStringExtra(FECHA_VENCE)
        val estado = intent.getStringExtra(ESTADO) ?: "pendiente"
        val estadoPago = intent.getStringExtra(ESTADO_PAGO) ?: "por_cobrar"

        txtCodigo.text = codigo
        txtFolio.text = "Pedido: $folio"
        txtEstadoPedido.text = "Estado: ${clsFormato.estado(estado)} · ${clsFormato.estadoPago(estadoPago)}"
        txtTotalPagar.text = "Total a pagar en cafetería: ${clsFormato.dinero(total)}"
        txtAvisoPago.text = "Apartamos tus productos por 60 minutos. Págalo en efectivo en caja antes de las " +
            "${clsFormato.hora(fechaVence)} o se cancelará."

        btnListo.setOnClickListener { terminar() }

        // Botón Cancelar: solo si el pedido sigue activo y sin pagar
        if (presentador.puedeCancelar(idPedido, estado, estadoPago)) {
            btnCancelarPedido.visibility = View.VISIBLE
            btnCancelarPedido.setOnClickListener { confirmarCancelacion() }
        } else {
            btnCancelarPedido.visibility = View.GONE
        }

        presentador.cargarProductos(idPedido)


        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                terminar()
            }
        })

        NavegacionCliente.configurarBarra(this, NavegacionCliente.PEDIDOS)
    }

    override fun onDestroy() {
        presentador.destruir()
        super.onDestroy()
    }

    private fun confirmarCancelacion() {
        AlertDialog.Builder(this)
            .setTitle("Cancelar pedido")
            .setMessage("¿Seguro que quieres cancelar este pedido? Los productos se liberarán y no se te cobrará nada.")
            .setPositiveButton("Sí, cancelar") { _, _ -> presentador.cancelar(idPedido) }
            .setNegativeButton("No", null)
            .show()
    }

    // "2 × Capuchino · $70.00" (una línea por producto)
    fun mostrarProductos(productos: List<dataProductoDetalle>) {
        if (productos.isEmpty()) {
            mostrarProductosNoDisponibles()
            return
        }
        txtProductos.text = productos.joinToString("\n") {
            "${it.cantidad} × ${it.nombre} · ${clsFormato.dinero(it.subtotal, false)}"
        }
    }

    fun mostrarProductosNoDisponibles() {
        txtProductos.text = "No se pudieron cargar los productos"
    }

    fun mostrarCancelando(cancelando: Boolean) {
        btnCancelarPedido.isEnabled = !cancelando
        btnListo.isEnabled = !cancelando
        btnCancelarPedido.text = if (cancelando) "Cancelando…" else "Cancelar pedido"
    }

    fun pedidoCancelado() {
        Toast.makeText(this, "Pedido cancelado", Toast.LENGTH_LONG).show()
        terminar()
    }

    fun sesionVencida() {
        NavegacionCliente.sesionVencida(this)
    }

    fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }

    private fun terminar() {
        if (!intent.getBooleanExtra(DESDE_MIS_PEDIDOS, false)) {
            NavegacionCliente.irAMisPedidosTrasPedido(this)
        }
        finish()
    }
}
