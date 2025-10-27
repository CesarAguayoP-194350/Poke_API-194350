package mx.uacj.alumno.pokeapi_194350

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dagger.hilt.android.AndroidEntryPoint
import mx.uacj.alumno.pokeapi_194350.ui.controladores.MenuPrincipal
import mx.uacj.alumno.pokeapi_194350.ui.pantallas.PantallaPrincipal
import mx.uacj.alumno.pokeapi_194350.ui.theme.PokeAPI194350Theme
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokeAPI194350Theme  {
               MenuPrincipal()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PokeAPI194350Theme {
        MenuPrincipal()
    }
}