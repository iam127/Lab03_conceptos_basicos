package com.tecsup.lab03_conceptos_basicos

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tecsup.lab03_conceptos_basicos.ui.theme.Lab03ConceptosBasicosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab03ConceptosBasicosTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Conversation(SampleData.conversationSample)
                }
            }
        }
    }
}

data class Message(val author: String, val body: String)

@Composable
fun MessageCard(msg: Message) {
    Row(modifier = Modifier.padding(all = 8.dp)) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Mantenemos el estado de si el mensaje está expandido o no en esta variable
        var isExpanded by remember { mutableStateOf(false) }
        // surfaceColor será actualizado gradualmente desde primary a surface
        val surfaceColor by animateColorAsState(
            if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        )

        // Modificamos la columna para que sea clickeable y actualice isExpanded
        Column(modifier = Modifier.clickable { isExpanded = !isExpanded }) {
            Text(
                text = msg.author,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleSmall
            )

            Spacer(modifier = Modifier.height(4.dp))

            Surface(
                shape = MaterialTheme.shapes.medium,
                tonalElevation = 1.dp,
                // surfaceColor es el color de la superficie
                color = surfaceColor,
                // animateContentSize cambiará el tamaño de la Surface gradualmente
                modifier = Modifier.animateContentSize().padding(1.dp)
            ) {
                Text(
                    text = msg.body,
                    modifier = Modifier.padding(all = 4.dp),
                    // Si el mensaje está expandido, mostramos todo su contenido,
                    // de lo contrario mostramos solo la primera línea
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun Conversation(messages: List<Message>) {
    LazyColumn {
        items(messages) { message ->
            MessageCard(message)
        }
    }
}

@Preview(name = "Light Mode")
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun PreviewMessageCard() {
    Lab03ConceptosBasicosTheme {
        Surface {
            MessageCard(
                msg = Message("Colega", "¡Echa un vistazo a Jetpack Compose, es genial!")
            )
        }
    }
}

object SampleData {
    // Datos de muestra para la conversación
    val conversationSample = listOf(
        Message(
            "Colega",
            "¡Prueba Jetpack Compose!"
        ),
        Message(
            "Colega",
            "En esta lista se muestran ejemplos de los distintos tipos de diseños y modificadores disponibles en Compose. También muestra cómo agrupar una aplicación, por ejemplo, con una barra superior."
        ),
        Message(
            "Colega",
            "Es realmente divertido usar Compose. Puedes crear tantas apps increíbles."
        ),
        Message(
            "Colega",
            "¡Solo busca en los ejemplos oficiales y verás!"
        ),
        Message(
            "Amigo",
            "Parece genial. Tengo que probarlo pronto."
        ),
        Message(
            "Colega",
            "¡Perfecto! Te encantará trabajar con Compose."
        ),
        Message(
            "Amigo",
            "¿Es muy diferente a las Views tradicionales de Android?"
        ),
        Message(
            "Colega",
            "Sí, es completamente declarativo. En lugar de imperativo, describes CÓMO debe verse la UI y Compose se encarga del resto."
        ),
        Message(
            "Amigo",
            "¡Suena increíble! Definitivamente lo probaré este fin de semana."
        ),
        Message(
            "Colega",
            "Te recomiendo empezar con los codelabs oficiales. Son muy buenos para aprender paso a paso."
        ),
        Message(
            "Amigo",
            "¡Gracias por el consejo! ¿Algún recurso específico que recomiendes?"
        ),
        Message(
            "Colega",
            "Los pathway de Android Basics with Compose son perfectos para empezar. También los samples en GitHub son muy útiles."
        )
    )
}