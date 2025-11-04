package com.example.cafeteria.Presentador

import com.example.cafeteria.Contrato.ContratoCafe
import com.example.cafeteria.Modelo.CafeData
import com.example.cafeteria.Modelo.CafeModelo

class CafePresentador(val vista: ContratoCafe.Vista): ContratoCafe.Presentador {

    private val modelo = CafeModelo()
    private var listaCafes: List<CafeData> = emptyList()
    override fun cargarListaDeCafes() {
        val lista = modelo.obtenerListaDeCafes()
        val nombres = lista.map { it.nombre } // Solo obtenemos los nombres
        vista.mostrarListaDeCafes(nombres)
    }

    override fun mostrarDetalleDelCafeSeleccionado() {
        val idSeleccionado = vista.obtenerIdCafeSeleccionado()
        vista.irAPantallaDeDetalle(idSeleccionado)
    }

}