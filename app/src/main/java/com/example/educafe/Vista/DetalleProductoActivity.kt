package com.example.educafe.Vista

import android.os.Bundle
import android.widget.TextView
import com.google.android.material.button.MaterialButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.educafe.Adaptador.GaleriaAdaptador
import com.example.educafe.Modelo.clsFormato
import com.example.educafe.Presentador.clsDetalleProductoPresentador
import com.example.educafe.R
import java.net.URI

class DetalleProductoActivity : AppCompatActivity() {

    companion object {
        const val PRODUCTO_ID = "PRODUCTO_ID"
        const val NOMBRE = "NOMBRE_PRODUCTO"
        const val DESCRIPCION = "DESCRIPCION_PRODUCTO"
        const val PRECIO = "PRECIO_PRODUCTO"
        const val IMAGEN = "IMAGEN_PRODUCTO"
        private const val URL_BASE = "https://manuelsh.somos4a.org/educafe_web/educafe_api/"
    }

    private lateinit var vpGaleria: ViewPager2
    private lateinit var txtIndicador: TextView
    private lateinit var adaptadorGaleria: GaleriaAdaptador
    private lateinit var presentador: clsDetalleProductoPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_producto)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<MaterialButton>(R.id.btnVolverDetalleProducto).setOnClickListener {
            finish()
        }


        vpGaleria = findViewById(R.id.vpGaleria)
        txtIndicador = findViewById(R.id.txtIndicador)
        adaptadorGaleria = GaleriaAdaptador(emptyList())
        vpGaleria.adapter = adaptadorGaleria


        vpGaleria.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                actualizarIndicador(position)
            }
        })

        val idProducto = intent.getIntExtra(PRODUCTO_ID, 0)
        findViewById<TextView>(R.id.txtDetalleNombre).text =
            intent.getStringExtra(NOMBRE) ?: ""
        findViewById<TextView>(R.id.txtDetalleDescripcion).text =
            intent.getStringExtra(DESCRIPCION)?.takeIf { it.isNotBlank() } ?: "Sin descripción"
        findViewById<TextView>(R.id.txtDetallePrecio).text =
            clsFormato.dinero(intent.getDoubleExtra(PRECIO, 0.0))

        presentador = clsDetalleProductoPresentador(this)
        presentador.cargarGaleria(idProducto, intent.getStringExtra(IMAGEN))
    }

    override fun onDestroy() {
        presentador.destruir()
        super.onDestroy()
    }

    fun mostrarImagenes(rutas: List<String>) {
        val urls = rutas.mapNotNull {
            runCatching { URI(URL_BASE).resolve(it).toString() }.getOrNull()
        }
        adaptadorGaleria.actualizarLista(urls)
        actualizarIndicador(0)
    }

    private fun actualizarIndicador(posicion: Int) {
        val total = adaptadorGaleria.itemCount
        txtIndicador.text = if (total > 1) "${posicion + 1} / $total" else ""
    }
}
