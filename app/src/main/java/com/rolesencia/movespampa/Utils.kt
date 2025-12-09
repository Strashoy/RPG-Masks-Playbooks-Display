package com.rolesencia.movespampa

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.rolesencia.movespampa.MovimientosMasksEN.TheBrain
import com.rolesencia.movespampa.MovimientosMasksEN.TheHarbinger
import com.rolesencia.movespampa.MovimientosMasksEN.TheNomad
import com.rolesencia.movespampa.MovimientosMasksEN.TheScion
import com.rolesencia.movespampa.MovimientosMasksEN.TheSoldier
import com.rolesencia.movespampa.R

// Esta función recibe texto con *asteriscos* y devuelve texto con negrita real
fun convertirTextoConNegritas(texto: String): AnnotatedString {
    val partes = texto.split("*")

    return buildAnnotatedString {
        partes.forEachIndexed { index, parte ->
            // Si el índice es impar (1, 3, 5...), es la parte que estaba entre asteriscos
            if (index % 2 == 1) {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(parte)
                }
            } else {
                // Si es par, es texto normal
                append(parte)
            }
        }
    }
}

// Importante: Necesitas acceso a R (tus recursos)

fun obtenerImagenDelLibreto(nombre: String): Int {
    // 1. Normalizamos: pasamos todo a minúsculas para no pelear con mayúsculas
    return when (nombre.lowercase()) {
        "alienígena","the outsider" -> R.drawable.alien_gena
        "compañero","the joined" -> R.drawable.compa_ero
        "condenada","the doomed" -> R.drawable.condenada
        "delincuente","the delinquent" -> R.drawable.delincuente
        "estrella", "the star" -> R.drawable.estrella
        "heredero","the legacy" -> R.drawable.heredero
        "inocente", "the innocent" -> R.drawable.inocente
        "janus","the janus" -> R.drawable.janus
        "nova","the nova" -> R.drawable.nova
        "protegida","the protégé" -> R.drawable.protegida
        "recién nacido","the newborn" -> R.drawable.reci_n_nacido
        "reformada","the reformed" -> R.drawable.reformada
        "símbolo","the beacon" -> R.drawable.s_mbolo
        "toro", "the bull" -> R.drawable.toro
        "transformado","the transformed" -> R.drawable.transformado
        "cerebro","the brain" -> R.drawable.cerebro
        "soldado","the soldier" -> R.drawable.soldado
        "heraldo","the harbinger" -> R.drawable.harbinger
        "nómada","the nomad" -> R.drawable.nomad
        "vástago","the scion" -> R.drawable.scion
        else -> R.drawable.toro_001
    }
}