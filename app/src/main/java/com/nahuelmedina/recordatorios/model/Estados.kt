package com.nahuelmedina.recordatorios.model

/** Estado de cada recordatorio. */
sealed class EstadoRecordatorio(val etiqueta: String) {
    data object Pendiente : EstadoRecordatorio("Pendiente")
    data object EnProgreso : EstadoRecordatorio("En progreso")
    data object Completado : EstadoRecordatorio("Completado")
}

/** Estado de la pantalla principal de la aplicación. */
sealed class EstadoPantalla {
    data object Cargando : EstadoPantalla()
    data object Vacia : EstadoPantalla()
    data class Exito(val recordatorios: List<Recordatorio>) : EstadoPantalla()
    data class Error(val mensaje: String) : EstadoPantalla()
}
