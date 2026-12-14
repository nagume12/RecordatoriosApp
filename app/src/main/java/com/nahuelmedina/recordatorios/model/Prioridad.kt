package com.nahuelmedina.recordatorios.model

/** Prioridades posibles: el conjunto es cerrado, por eso es una sealed class. */
sealed class Prioridad(val etiqueta: String, val nivel: Int) {
    data object Alta : Prioridad("Alta", 3)
    data object Media : Prioridad("Media", 2)
    data object Baja : Prioridad("Baja", 1)
}
