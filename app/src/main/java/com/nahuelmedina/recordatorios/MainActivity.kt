package com.nahuelmedina.recordatorios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nahuelmedina.recordatorios.data.DatosSimulados
import com.nahuelmedina.recordatorios.ui.PantallaRecordatorios
import com.nahuelmedina.recordatorios.ui.theme.RecordatoriosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecordatoriosTheme {
                PantallaRecordatorios(DatosSimulados.estadoPantalla())
            }
        }
    }
}
