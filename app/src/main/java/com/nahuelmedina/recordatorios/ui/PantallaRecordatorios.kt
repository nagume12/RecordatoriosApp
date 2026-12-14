package com.nahuelmedina.recordatorios.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nahuelmedina.recordatorios.data.DatosSimulados
import com.nahuelmedina.recordatorios.model.EstadoPantalla
import com.nahuelmedina.recordatorios.model.EstadoRecordatorio
import com.nahuelmedina.recordatorios.model.Prioridad
import com.nahuelmedina.recordatorios.model.Recordatorio
import com.nahuelmedina.recordatorios.ui.theme.RecordatoriosTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRecordatorios(estado: EstadoPantalla) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mis recordatorios") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (estado) {
                EstadoPantalla.Cargando -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                EstadoPantalla.Vacia -> Text("No hay recordatorios", Modifier.align(Alignment.Center))
                is EstadoPantalla.Error -> Text(estado.mensaje, Modifier.align(Alignment.Center))
                is EstadoPantalla.Exito -> ListaRecordatorios(estado.recordatorios)
            }
        }
    }
}

@Composable
private fun ListaRecordatorios(recordatorios: List<Recordatorio>) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Resumen() }
        items(recordatorios, key = { it.id }) { TarjetaRecordatorio(it) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Resumen() {
    val pendientes = DatosSimulados.filtrarPorEstado(EstadoRecordatorio.Pendiente).size
    val altaPrioridad = DatosSimulados.filtrarPorPrioridad(Prioridad.Alta).size
    Column {
        Text(
            "$pendientes pendientes · $altaPrioridad de prioridad alta",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(Modifier.padding(4.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DatosSimulados.categorias.forEach { categoria ->
                AssistChip(
                    onClick = {},
                    label = { Text(categoria.nombre) },
                    leadingIcon = { Punto(DatosSimulados.coloresPorCategoria[categoria] ?: Color.Gray) },
                )
            }
        }
    }
}

@Composable
private fun TarjetaRecordatorio(recordatorio: Recordatorio) {
    val color = DatosSimulados.coloresPorCategoria[recordatorio.categoria] ?: Color.Gray
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(width = 6.dp, height = 56.dp)
                    .background(color, MaterialTheme.shapes.small)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    recordatorio.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    recordatorio.categoria.nombre,
                    style = MaterialTheme.typography.bodyMedium,
                    color = color
                )
                recordatorio.fechaLimite?.let {
                    Text("Vence: $it", style = MaterialTheme.typography.bodySmall)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "Prioridad ${recordatorio.prioridad.etiqueta}",
                    style = MaterialTheme.typography.labelLarge,
                    color = colorPrioridad(recordatorio.prioridad)
                )
                Text(recordatorio.estado.etiqueta, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun Punto(color: Color) {
    Box(Modifier.size(10.dp).background(color, CircleShape))
}

private fun colorPrioridad(prioridad: Prioridad): Color = when (prioridad) {
    Prioridad.Alta -> Color(0xFFC62828)
    Prioridad.Media -> Color(0xFFEF6C00)
    Prioridad.Baja -> Color(0xFF2E7D32)
}

@Preview(showBackground = true)
@Composable
private fun PantallaRecordatoriosPreview() {
    RecordatoriosTheme { PantallaRecordatorios(DatosSimulados.estadoPantalla()) }
}
