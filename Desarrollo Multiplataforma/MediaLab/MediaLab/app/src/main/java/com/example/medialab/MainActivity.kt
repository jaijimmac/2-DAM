package com.example.medialab

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.medialab.ui.theme.MediaLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediaLabTheme {
                MediaLabApp()
            }
        }
    }
}

@Composable
fun MediaLabApp() {
    var mostrarPrimera by remember { mutableStateOf(true) }
    var mensaje by remember {
        mutableStateOf("Todavía no has reproducido el sonido.")
    }
    val context = LocalContext.current
    val reproductor = remember(context) {
        MediaPlayer.create(context, R.raw.sonido)
    }
    DisposableEffect(reproductor) {
        reproductor?.setOnCompletionListener {
            mensaje = "El sonido ha terminado."
        }
        onDispose {
            reproductor?.release()
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("MediaLab 0.1",
            style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        Image(
            painter = painterResource(
                id = if (mostrarPrimera)
                    R.drawable.paisaje_uno
                else R.drawable.paisaje_dos
            ),
            contentDescription = "Paisaje de muestra",
            modifier = Modifier.fillMaxWidth().height(210.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            mostrarPrimera = !mostrarPrimera
        }) {
            Text("Cambiar imagen")
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            val player = reproductor
            if (player == null) {
                mensaje = "No se ha podido abrir el sonido."
            } else {
                try {
                    player.seekTo(0)
                    player.start()
                    mensaje = "Reproduciendo sonido..."
                } catch (e: IllegalStateException) {
                    mensaje = "Error al reproducir el sonido."
                }
            }
        }) {
            Text("Reproducir sonido")
        }
        Spacer(Modifier.height(12.dp))
        Text(mensaje)
    }
}
