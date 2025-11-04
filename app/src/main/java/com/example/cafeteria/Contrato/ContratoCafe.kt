package com.example.cafeteria.Contrato

import com.example.cafeteria.Modelo.CafeData

interface ContratoCafe {
    interface Presentador {
        // Carga la lista de cafés desde el repositorio
        fun cargarListaDeCafes()

        // Acción cuando el usuario presiona “Ver detalles”
        fun mostrarDetalleDelCafeSeleccionado()
    }

    interface Vista {
        // Muestra los nombres de los cafés (en un Spinner)
        fun mostrarListaDeCafes(nombres: List<String>)

        // Abre la pantalla de detalle enviando el id del café seleccionado
        fun irAPantallaDeDetalle(idCafe: Int)

        // Retorna el ID del café actualmente seleccionado
        fun obtenerIdCafeSeleccionado(): Int
    }
}