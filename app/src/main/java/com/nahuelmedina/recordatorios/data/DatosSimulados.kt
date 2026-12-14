package com.nahuelmedina.recordatorios.data

import android.util.Log
import androidx.compose.ui.graphics.Color
import com.nahuelmedina.recordatorios.model.Categoria
import com.nahuelmedina.recordatorios.model.EstadoPantalla
import com.nahuelmedina.recordatorios.model.EstadoRecordatorio
import com.nahuelmedina.recordatorios.model.Prioridad
import com.nahuelmedina.recordatorios.model.Recordatorio

/** Datos simulados de la primera etapa (todavía sin persistencia ni red). */
object DatosSimulados {

    private const val TAG = "DatosSimulados"

    private val trabajo = Categoria("Trabajo")
    private val estudio = Categoria("Estudio")
    private val salud = Categoria("Salud")
    private val hogar = Categoria("Hogar")

    /** Map: cada categoría asociada a su etiqueta de color. */
    val coloresPorCategoria: Map<Categoria, Color> = mapOf(
        trabajo to Color(0xFF1E88E5),
        estudio to Color(0xFF8E24AA),
        salud to Color(0xFF43A047),
        hogar to Color(0xFFFB8C00)
    )

    /** List: recordatorios simulados. Cada uno pasa por las validaciones del modelo. */
    val recordatorios: List<Recordatorio> = listOfNotNull(
        crear { Recordatorio(1, "Entregar informe mensual", trabajo, Prioridad.Alta, EstadoRecordatorio.Pendiente, fechaLimite = "15/12/2026", minutosAntesDelAviso = 60) },
        crear { Recordatorio(2, "Estudiar Kotlin y Compose", estudio, Prioridad.Media, EstadoRecordatorio.EnProgreso, descripcion = "Data classes y sealed classes") },
        crear { Recordatorio(3, "Turno con el médico", salud, Prioridad.Alta, EstadoRecordatorio.Pendiente, fechaLimite = "18/12/2026", ubicacion = "Hospital Regional") },
        crear { Recordatorio(4, "Pagar la boleta de luz", hogar, Prioridad.Media, EstadoRecordatorio.Completado) },
        crear { Recordatorio(5, "Reunión de equipo", Categoria("Trabajo"), Prioridad.Baja, EstadoRecordatorio.Completado, ubicacion = "Oficina central") },
        crear { Recordatorio(6, "Comprar alimentos", hogar, Prioridad.Baja, EstadoRecordatorio.Pendiente, minutosAntesDelAviso = 30) },
        // Dato inválido a propósito: la validación lo rechaza y no entra a la lista.
        crear { Recordatorio(7, "   ", estudio, Prioridad.Alta, EstadoRecordatorio.Pendiente) }
    )

    /** Set: categorías sin repetir ("Trabajo" aparece dos veces en la lista, pero queda una sola). */
    val categorias: Set<Categoria> = recordatorios.map { it.categoria }.toSet()

    fun filtrarPorEstado(estado: EstadoRecordatorio): List<Recordatorio> =
        recordatorios.filter { it.estado == estado }

    fun filtrarPorPrioridad(prioridad: Prioridad): List<Recordatorio> =
        recordatorios.filter { it.prioridad == prioridad }

    fun estadoPantalla(): EstadoPantalla =
        if (recordatorios.isEmpty()) EstadoPantalla.Vacia else EstadoPantalla.Exito(recordatorios)

    private fun crear(constructor: () -> Recordatorio): Recordatorio? =
        runCatching(constructor)
            .onFailure { Log.w(TAG, "Recordatorio rechazado: ${it.message}") }
            .getOrNull()
}
