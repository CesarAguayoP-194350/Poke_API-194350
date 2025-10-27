package mx.uacj.alumno.pokeapi_194350.ui.moleculas

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import mx.uacj.alumno.pokeapi_194350.modelos.Pokemon
import java.lang.reflect.Modifier

@Composable
fun PokemonLista(pokemon: Pokemon, modificador: Modifier = Modifier){
    Column(modificador) {
        Text("Nombre: ${pokemon.name}")
        Text("Altura: ${pokemon.height}")
        Text("Peso: ${pokemon.weight}")
    }
}