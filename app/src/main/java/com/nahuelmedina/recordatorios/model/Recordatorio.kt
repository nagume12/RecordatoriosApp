package com.nahuelmedina.recordatorios.model

/**
 * Recordatorio inmutable. Los datos opcionales (descripción, fecha límite,
 * ubicación y aviso) usan tipos nulables porque no todos los recordatorios los tienen.
 * Las reglas de validación del bloque init impiden crear un recordatorio inválido.
 */
data class Recordatorio(
    val id: Int,
    val titulo: String,
    val categoria: Categoria,
    val prioridad: Prioridad,
    val estado: EstadoRecordatorio,
    val descripcion: String? = null,
    val fechaLimite: String? = null,
    val ubicacion: String? = null,
    val minutosAntesDelAviso: Int? = null
) {
    init {
        require(id > 0) { "El id debe ser positivo" }
        require(titulo.isNotBlank()) { "El título no puede estar vacío" }
        require(titulo.length <= MAX_TITULO) { "Título demasiado largo" }
        require(minutosAntesDelAviso == null || minutosAntesDelAviso > 0) {
            "El aviso debe programarse con minutos positivos"
        }
    }

    companion object {
        const val MAX_TITULO = 40
    }
}

/** Categoría del recordatorio. Al ser data class, dos categorías con el mismo nombre son iguales. */
data class Categoria(val nombre: String) {
    init {
        require(nombre.isNotBlank()) { "La categoría necesita un nombre" }
    }
}
