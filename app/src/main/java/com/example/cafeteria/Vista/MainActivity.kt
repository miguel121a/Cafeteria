package com.example.cafeteria.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.cafeteria.Contrato.ContratoCafe
import com.example.cafeteria.Modelo.CafeData
import com.example.cafeteria.Presentador.CafePresentador
import com.example.cafeteria.R
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), ContratoCafe.Vista {

    private lateinit var spinnerCafes: Spinner
    private lateinit var btnVerDetalles: Button
    private lateinit var presentador: CafePresentador
    private var listaCafes: List<String> = emptyList()
    private var idSeleccionado: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCafes = findViewById(R.id.spinnerCafes)
        btnVerDetalles = findViewById(R.id.btnDetalles)

        presentador = CafePresentador(this)
        presentador.cargarListaDeCafes()

        spinnerCafes.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: android.view.View,
                position: Int,
                id: Long
            ) {
                // Guardamos el ID según la posición (suma 1 porque el ID empieza en 1)
                idSeleccionado = position + 1
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                idSeleccionado = -1
            }
        }

        btnVerDetalles.setOnClickListener {
            presentador.mostrarDetalleDelCafeSeleccionado()
        }
    }
    override fun mostrarListaDeCafes(nombres: List<String>) {
        listaCafes = nombres
        val adaptador = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            listaCafes
        )
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafes.adapter = adaptador
    }

    override fun irAPantallaDeDetalle(idCafe: Int) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("idCafe", idCafe)
        startActivity(intent)
    }

    override fun obtenerIdCafeSeleccionado(): Int {
        return idSeleccionado
    }
}