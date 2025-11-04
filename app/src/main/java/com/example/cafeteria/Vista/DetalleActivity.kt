package com.example.cafeteria.Vista

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.cafeteria.Contrato.DetalleContrato
import com.example.cafeteria.Presentador.DetallePresentador
import com.example.cafeteria.R

class DetalleActivity : AppCompatActivity(), DetalleContrato.Vista {

    private lateinit var txtNombre: TextView
    private lateinit var txtDescripcion: TextView
    private lateinit var txtPrecio: TextView
    private lateinit var txtStock: TextView
    private lateinit var txtTotal: TextView
    private lateinit var txtError: TextView
    private lateinit var edtCantidad: EditText

    private lateinit var presentador: DetallePresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalles)

        // Vinculamos la UI
        txtNombre = findViewById(R.id.txtNombre)
        txtDescripcion = findViewById(R.id.txtDescripcion)
        txtPrecio = findViewById(R.id.txtPrecio)
        txtStock = findViewById(R.id.txtStock)
        txtTotal = findViewById(R.id.txtTotal)
        txtError = findViewById(R.id.txtError)
        edtCantidad = findViewById(R.id.edtCantidad)

        // Creamos el presentador
        presentador = DetallePresentador(this)

        // Obtenemos el ID del café que viene de MainActivity
        val idCafe = intent.getIntExtra("idCafe", -1)
        if (idCafe != -1) {
            presentador.cargarCafePorId(idCafe)
        }

        // Detecta cuando el usuario cambia la cantidad
        edtCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presentador.calcularTotalDeCompra(cantidad)
            }
        })
    }
    override fun mostrarDatosDelCafe(
        nombre: String,
        descripcion: String,
        precio: Double,
        stock: Int
    ) {
        txtNombre.text = nombre
        txtDescripcion.text = descripcion
        txtPrecio.text = String.format("$%.2f", precio)
        txtStock.text = stock.toString()
    }

    override fun mostrarTotalCalculado(total: String, hayError: Boolean) {
        txtTotal.text = "Total a pagar: $total"
        txtTotal.setTextColor(if (hayError) 0xFFFF0000.toInt() else 0xFF2E7D32.toInt())
    }

    override fun mostrarMensajeDeError(mensaje: String, visible: Boolean) {
        txtError.text = mensaje
        txtError.visibility = if (visible) View.VISIBLE else View.GONE
    }
}
