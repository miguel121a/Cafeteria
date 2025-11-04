package com.example.cafeteria.Presentador

import com.example.cafeteria.Contrato.DetalleContrato
import com.example.cafeteria.Modelo.CafeData
import com.example.cafeteria.Modelo.CafeModelo

class DetallePresentador(private val vista: DetalleContrato.Vista): DetalleContrato.Presentador {

    private val modelo = CafeModelo()
    private var cafeSeleccionado: CafeData? = null
    override fun cargarCafePorId(idCafe: Int) {
        val cafe = modelo.buscarCafePorId(idCafe)

        if (cafe != null) {
            cafeSeleccionado = cafe
            vista.mostrarDatosDelCafe(
                cafe.nombre,
                cafe.descripcion,
                cafe.precio,
                cafe.stock
            )
            vista.mostrarMensajeDeError("", false)
        } else {
            vista.mostrarMensajeDeError("No se encontró el café seleccionado.", true)
        }
    }

    override fun calcularTotalDeCompra(cantidad: Int) {
        val cafe = cafeSeleccionado

        if (cafe == null) {
            vista.mostrarMensajeDeError("Primero debes cargar un café válido.", true)
            return
        }

        if (cantidad <= 0) {
            vista.mostrarMensajeDeError("La cantidad debe ser mayor a 0.", true)
            vista.mostrarTotalCalculado("$0.00", true)
            return
        }

        if (cantidad > cafe.stock) {
            vista.mostrarMensajeDeError("Stock insuficiente. Máximo disponible: ${cafe.stock}.", true)
            vista.mostrarTotalCalculado("$0.00", true)
            return
        }

        // Si pasa las validaciones, se calcula el total
        val total = cantidad * cafe.precio
        val totalFormateado = String.format("$%.2f", total)

        vista.mostrarMensajeDeError("", false)
        vista.mostrarTotalCalculado(totalFormateado, false)
    }
}