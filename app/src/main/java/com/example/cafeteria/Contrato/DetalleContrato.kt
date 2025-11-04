package com.example.cafeteria.Contrato

interface DetalleContrato {
    interface Vista {
        // Muestra los datos del café seleccionado
        fun mostrarDatosDelCafe(nombre: String, descripcion: String, precio: Double, stock: Int)

        // Muestra el total calculado (si hay error, cambia el color o el estilo)
        fun mostrarTotalCalculado(total: String, hayError: Boolean)

        // Muestra u oculta un mensaje de error
        fun mostrarMensajeDeError(mensaje: String, visible: Boolean)
    }

    interface Presentador {
        // Carga el café por su ID
        fun cargarCafePorId(idCafe: Int)

        // Calcula el total al cambiar la cantidad
        fun calcularTotalDeCompra(cantidad: Int)
    }
}