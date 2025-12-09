package com.rolesencia.movespampa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.rolesencia.movespampa.ui.theme.MovesPampaTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class) // TopAppBar es experimental aún en algunas versiones
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MovesPampaTheme {
                // Memoria de Libretos extendidos de LazyColumn
                // Clave: String (Nombre del libreto) -> Valor: Boolean (¿Está abierto?)
                val estadosExpansion = remember { mutableStateMapOf<String, Boolean>() }
                // Memoria de idioma elegido y elección de lista acorde
                var esIngles by rememberSaveable { mutableStateOf(false) }
                val coleccionActual = if (esIngles) MovimientosMasksEN.ColectionComplete else MovimientosMasks.ColeccionCompleta
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text(if (esIngles) "Playbook Moves" else "Movimientos de Libreto") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary,
                            ),
                            actions = {
                                // Aquí ponemos el botón de idioma
                                IconButton(onClick = { esIngles = !esIngles }) {
                                    val iconoBandera = if (esIngles) R.drawable.bandera_us else R.drawable.bandera_es
                                    Icon(
                                        painter = painterResource(id = iconoBandera),
                                        contentDescription = "Cambiar Idioma",
                                        modifier = Modifier.size(24.dp),
                                        tint = Color.Unspecified
                                    )
                                }
                            }
                        )
                    }) {
                    innerPadding ->

                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        coleccionActual.forEach { listaDeUnLibreto ->
                            val nombreDelLibreto = listaDeUnLibreto.first().libreto

                        // 2. LEEMOS EL ESTADO ACTUAL (Si no existe, es false por defecto)
                        val estaAbierto = estadosExpansion[nombreDelLibreto] ?: false

                            seccionLibreto(
                                nombre = nombreDelLibreto,
                                movimientos = listaDeUnLibreto,
                                estaAbierto = estaAbierto, // Recibe información
                                alTocarCabecera = {
                                    estadosExpansion[nombreDelLibreto] = !estaAbierto
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

data class MovesMasks(val libreto:String, val movimiento:String, val descripcion:String)

@Composable
fun ItemMovimiento(msg:MovesMasks) {
    // Mantenemos registro de si el mensaje está expandido o no en esta variable
    var estaExpandido by remember { mutableStateOf(false) }
    // colorFondo va a actualizar progresivamente de un color al otro
    val colorFondo by animateColorAsState(
        if (estaExpandido) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        label = "colorFondo")

    val colorTexto by animateColorAsState(
        if (estaExpandido) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primary,
        label = "colorTexto")
    // Alineación de texto dinámica
    val alineacionTexto = if (!estaExpandido) TextAlign.Center else TextAlign.Start

    // Diseño de la tarjeta sola
    Surface(
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 1.dp,
        color = colorFondo,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 16.dp) // Un poco de margen a los lados
            .clickable { estaExpandido = !estaExpandido }
            .animateContentSize() // ¡Importante para suavizar la animación!
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            // TÍTULO DEL MOVIMIENTO
            Text(
                text = msg.movimiento,
                color = colorTexto,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center, // Centrado queda épico en RPGs
                modifier = Modifier.fillMaxWidth()
            )

            // DESCRIPCIÓN (Solo si está expandido)
            if (estaExpandido) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = convertirTextoConNegritas(msg.descripcion),
                    color = colorTexto,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}

@Composable
fun CabeceraLibreto(nombreLibreto:String) {
    // Buscamos imagen por nombre
    val imagenID = obtenerImagenDelLibreto(nombreLibreto)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp), // Buen espacio para separar secciones
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // La Imagen (Avatar)
        Image(
            painter = painterResource(id = imagenID),
            contentDescription = "Avatar de $nombreLibreto",
            modifier = Modifier
                .size(60.dp) // Un poco más grande para destacar
                .clip(CircleShape)
                .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // El Nombre del Libreto (Grande)
        Text(
            text = nombreLibreto,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
            )
    }
}

fun LazyListScope.seccionLibreto(
    nombre: String,
    movimientos: List<MovesMasks>,
    estaAbierto: Boolean,
    alTocarCabecera: () -> Unit
) {
    item {
        // Hacemos clickable la Cabecera poniéndola dentro de una Surface
        Surface(
            modifier = Modifier.clickable { alTocarCabecera() } // Acá activamos el click
        ) {
            CabeceraLibreto(nombreLibreto = nombre)
        }

    }
    if (estaAbierto) {
        items(movimientos) { movimiento ->
            ItemMovimiento(msg = movimiento)
        }
    }
}
/*
@Preview(showBackground = true)
@Composable
fun PreviewMovimientos() {
    MovesPampaTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
                innerPadding ->
            // Creación de memoria que sobrevive a recomposición de LazyColumn
            // Clave: String (Nombre del libreto) -> Valor: Boolean (¿Está abierto?)
            val estadosExpansion = remember { mutableStateMapOf<String, Boolean>() }
            LazyColumn(modifier = Modifier.padding(innerPadding)) {


                MovimientosMasks.ColeccionCompleta.forEach { listaDeUnLibreto ->
                    val nombreDelLibreto = listaDeUnLibreto.first().libreto

                    // 2. LEEMOS EL ESTADO ACTUAL (Si no existe, es false por defecto)
                    val estaAbierto = estadosExpansion[nombreDelLibreto] ?: false

                    seccionLibreto(
                        nombre = nombreDelLibreto,
                        movimientos = listaDeUnLibreto,
                        estaAbierto = estaAbierto, // Recibe información
                        alTocarCabecera = {
                            estadosExpansion[nombreDelLibreto] = !estaAbierto
                        }
                    )
                }
            }
        }
    }
}*/