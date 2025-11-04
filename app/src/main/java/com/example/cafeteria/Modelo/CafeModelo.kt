package com.example.cafeteria.Modelo

import com.example.cafeteria.Contrato.ContratoCafe

class CafeModelo{
    // Devuelve una lista con todas las variedades de café
    fun obtenerListaDeCafes(): List<CafeData> {
        return listOf(
            CafeData(1, "Espresso Americano", "Café clásico, suave y aromático.", 2.50, 100),
            CafeData(2, "Latte Macchiato", "Leche manchada con un toque de espresso.", 3.50, 80),
            CafeData(3, "Mocha", "Espresso con chocolate y leche vaporizada.", 4.00, 60),
            CafeData(4, "Cappuccino", "Espresso con leche y espuma cremosa.", 3.25, 75),
            CafeData(5, "Cold Brew", "Café frío, intenso y bajo en acidez.", 4.50, 50),
            CafeData(6, "Caramel Frappé", "Café helado con leche y caramelo.", 5.00, 40),
            CafeData(7, "Geisha de Panamá", "Variedad exótica con notas florales.", 8.00, 15),
            CafeData(8, "Bourbon Rojo", "Cuerpo medio con notas a frutos rojos.", 5.50, 30),
            CafeData(9, "Kopi Luwak", "Café de Indonesia, el más exótico.", 15.00, 10),
            CafeData(10, "Ristretto", "Espresso corto, intenso y concentrado.", 2.25, 90)
        )
    }

    // Busca un café por su ID y lo devuelve (o null si no existe)
    fun buscarCafePorId(idCafe: Int): CafeData? {
        return obtenerListaDeCafes().firstOrNull { it.id == idCafe }
    }
}