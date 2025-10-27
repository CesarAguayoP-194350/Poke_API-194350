package mx.uacj.alumno.pokeapi_194350.ui.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.uacj.alumno.pokeapi_194350.modelos.Pokemon

@Composable
fun PantallaPokemon(modifier: Modifier = Modifier, pokemon: Pokemon){
    Column(modifier = modifier) {
        Text("Nombre: ${pokemon.name}")
        //Text("Tipo: ${pokemon}")
        for(tipos in pokemon.types){
            Text("tipo: ${tipos.type.name}")
        }
        Row {
            for (estadistica in pokemon.stats) {
                //Text("Estadistica: ${estadistica}", modifier = Modifier.padding(5.dp))
                Column {
                    Text("${estadistica.stat.name}")
                    //Spacer(Modifier.weight(0.8f))

                    Text("Base: ${estadistica.base_stat}")
                    //Spacer(Modifier.weight(0.8f))

                    Text("Esfuerzo: ${estadistica.effort}")
            }
        }
        Column {

        }
    }
}

@Preview
@Composable
fun previsualizacion_PantallaPokemon() {
    // PantallaPokemon()
}