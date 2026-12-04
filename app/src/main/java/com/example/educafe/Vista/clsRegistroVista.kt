package com.example.educafe.Vista

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.educafe.R
import com.example.educafe.Modelo.clsRegistroRespuesta
import com.example.educafe.Presentador.clsRegistroPresentador

class clsRegistroVista : AppCompatActivity(),
    clsRegistroPresentador.VistaRegistro {

    private lateinit var txtNombreRegistro: EditText
    private lateinit var txtApellidoPaterno: EditText
    private lateinit var txtApellidoMaterno: EditText

    private lateinit var txtCalle: EditText
    private lateinit var txtNumeroCasa: EditText
    private lateinit var txtColonia: EditText
    private lateinit var txtCiudad: EditText
    private lateinit var txtEstado: EditText

    private lateinit var txtUsuarioRegistro: EditText
    private lateinit var txtCelularRegistro: EditText
    private lateinit var txtPasswordRegistro: EditText
    private lateinit var txtConfirmarPassword: EditText

    private lateinit var btnCrearCuenta: Button
    private lateinit var btnRegresarRegistro: TextView
    private lateinit var btnVerPasswordRegistro: ImageView
    private lateinit var btnVerConfirmarPassword: ImageView
    private lateinit var txtCorreoRegistro: EditText
    private lateinit var txtCodigoPostalRegistro: EditText


    private lateinit var presentador: clsRegistroPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_registro)


        txtNombreRegistro = findViewById(R.id.txtNombreRegistro)
        txtApellidoPaterno = findViewById(R.id.txtApellidoPaterno)
        txtApellidoMaterno = findViewById(R.id.txtApellidoMaterno)

        txtCalle = findViewById(R.id.txtCalle)
        txtNumeroCasa = findViewById(R.id.txtNumeroCasa)
        txtColonia = findViewById(R.id.txtColonia)
        txtCiudad = findViewById(R.id.txtCiudad)
        txtEstado = findViewById(R.id.txtEstado)


        habilitarCamposDireccion()
        txtCorreoRegistro = findViewById(R.id.txtCorreoRegistro)
        txtCodigoPostalRegistro = findViewById(R.id.txtCodigoPostalRegistro)


        txtUsuarioRegistro = findViewById(R.id.txtUsuarioRegistro)
        txtCelularRegistro = findViewById(R.id.txtCelularRegistro)
        txtPasswordRegistro = findViewById(R.id.txtPasswordRegistro)
        txtConfirmarPassword = findViewById(R.id.txtConfirmarPassword)


        btnCrearCuenta = findViewById(R.id.btnCrearCuenta)
        btnRegresarRegistro = findViewById(R.id.btnRegresarRegistro)

        btnVerPasswordRegistro =
            findViewById(R.id.btnVerPasswordRegistro)

        btnVerConfirmarPassword =
            findViewById(R.id.btnVerConfirmarPassword)


        presentador = clsRegistroPresentador(
            this,
            lifecycleScope
        )


        btnRegresarRegistro.setOnClickListener {
            finish()
        }


        btnCrearCuenta.setOnClickListener {
            registrarCliente()
        }


        btnVerPasswordRegistro.setOnClickListener {

            cambiarVisibilidadPassword(
                txtPasswordRegistro,
                btnVerPasswordRegistro
            )
        }

        btnVerConfirmarPassword.setOnClickListener {

            cambiarVisibilidadPassword(
                txtConfirmarPassword,
                btnVerConfirmarPassword
            )
        }
    }

    private fun habilitarCamposDireccion() {

        val camposDireccion = listOf(
            txtCalle,
            txtNumeroCasa,
            txtColonia,
            txtCiudad,
            txtEstado
        )

        camposDireccion.forEach { campo ->

            campo.isEnabled = true
            campo.isFocusable = true
            campo.isFocusableInTouchMode = true
            campo.isClickable = true
            campo.isCursorVisible = true
            campo.alpha = 1f
        }


        txtCalle.hint = "Ej. Av. Universidad"
        txtNumeroCasa.hint = "123"
        txtColonia.hint = "Ej. Centro"
        txtCiudad.hint = "Ej. Huejutla"
        txtEstado.hint = "Ej. Hidalgo"
    }


    private fun registrarCliente() {

        val nombres =
            txtNombreRegistro.text.toString().trim()

        val apellidoPaterno =
            txtApellidoPaterno.text.toString().trim()

        val apellidoMaterno =
            txtApellidoMaterno.text.toString().trim()

        val calle =
            txtCalle.text.toString().trim()

        val numeroCasa =
            txtNumeroCasa.text.toString().trim()

        val colonia =
            txtColonia.text.toString().trim()

        val ciudad =
            txtCiudad.text.toString().trim()

        val estado =
            txtEstado.text.toString().trim()

        val usuario =
            txtUsuarioRegistro.text.toString().trim()

        val celular =
            txtCelularRegistro.text.toString().trim()

        val password =
            txtPasswordRegistro.text.toString()

        val confirmarPassword =
            txtConfirmarPassword.text.toString()

        // Validar datos personales.
        if (nombres.isBlank()) {
            txtNombreRegistro.error = "Ingresa tu nombre"
            txtNombreRegistro.requestFocus()
            return
        }

        if (apellidoPaterno.isBlank()) {
            txtApellidoPaterno.error = "Ingresa tu apellido paterno"
            txtApellidoPaterno.requestFocus()
            return
        }

        // Validar dirección.
        if (calle.isBlank()) {
            txtCalle.error = "Ingresa tu calle"
            txtCalle.requestFocus()
            return
        }

        if (numeroCasa.isBlank()) {
            txtNumeroCasa.error = "Ingresa el número de casa o S/N"
            txtNumeroCasa.requestFocus()
            return
        }

        if (colonia.isBlank()) {
            txtColonia.error = "Ingresa tu colonia"
            txtColonia.requestFocus()
            return
        }

        if (ciudad.isBlank()) {
            txtCiudad.error = "Ingresa tu ciudad"
            txtCiudad.requestFocus()
            return
        }

        if (estado.isBlank()) {
            txtEstado.error = "Ingresa tu estado"
            txtEstado.requestFocus()
            return
        }


        val nombreCompleto = listOf(
            nombres,
            apellidoPaterno,
            apellidoMaterno
        ).filter {
            it.isNotBlank()
        }.joinToString(" ")

        val correo = txtCorreoRegistro.text.toString().trim()
        val codigoPostal = txtCodigoPostalRegistro.text.toString().trim()

        if (correo.length > 120 ||
            !android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()
        ) {
            txtCorreoRegistro.error = "Ingresa un correo electrónico válido"
            txtCorreoRegistro.requestFocus()
            return
        }

        if (!codigoPostal.matches(Regex("[0-9]{5}"))) {
            txtCodigoPostalRegistro.error = "Ingresa un código postal de 5 dígitos"
            txtCodigoPostalRegistro.requestFocus()
            return
        }


        presentador.registrarCliente(
            nombre = nombres,
            apellidoPaterno = apellidoPaterno,
            apellidoMaterno = apellidoMaterno,
            correo = correo,
            codigoPostal = codigoPostal,
            usuario = usuario,
            celular = celular,
            password = password,
            confirmarPassword = confirmarPassword,
            calle = calle,
            numeroCasa = numeroCasa,
            colonia = colonia,
            ciudad = ciudad,
            estado = estado
        )
    }


    private fun cambiarVisibilidadPassword(
        campo: EditText,
        icono: ImageView
    ) {

        val posicionInicio = campo.selectionStart
        val posicionFin = campo.selectionEnd

        val passwordOculta =
            campo.transformationMethod is PasswordTransformationMethod

        if (passwordOculta) {

            campo.transformationMethod = null

            icono.setImageResource(
                R.drawable.ic_ojo_cerrado
            )

            icono.contentDescription =
                "Ocultar contraseña"

        } else {

            campo.transformationMethod =
                PasswordTransformationMethod.getInstance()

            icono.setImageResource(
                R.drawable.ic_ojo
            )

            icono.contentDescription =
                "Mostrar contraseña"
        }


        val longitud = campo.text.length

        campo.setSelection(
            posicionInicio.coerceIn(0, longitud),
            posicionFin.coerceIn(0, longitud)
        )
    }


    override fun mostrarCarga(cargando: Boolean) {

        btnCrearCuenta.isEnabled = !cargando

        btnCrearCuenta.text = if (cargando) {
            "Creando cuenta..."
        } else {
            "Crear cuenta"
        }
    }


    override fun mostrarError(mensaje: String) {

        Toast.makeText(
            this,
            mensaje,
            Toast.LENGTH_LONG
        ).show()
    }


    override fun registroCorrecto(datos: clsRegistroRespuesta) {

        val ventana = Intent(
            this,
            clsCuentaCreadaVista::class.java
        )

        ventana.putExtra("nombre", datos.nombre)
        ventana.putExtra("usuario", datos.usuario)
        ventana.putExtra("celular", datos.celular)

        startActivity(ventana)

        finish()
    }
}
