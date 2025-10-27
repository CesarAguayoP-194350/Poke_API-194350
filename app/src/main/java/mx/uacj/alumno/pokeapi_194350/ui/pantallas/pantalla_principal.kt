package mx.uacj.alumno.pokeapi_194350.ui.pantallas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.core.provider.FontsContractCompat.Columns
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import mx.uacj.alumno.pokeapi_194350.modelos.Pokemon
import mx.uacj.alumno.pokeapi_194350.viewmodels.PokemonesViewModel

@Composable
fun PantallaPrincipal(modificador: Modifier = Modifier,
                      controlador_pokemones: PokemonesViewModel = hiltViewModel())
{
    val controlador_navegacion = rememberNavController()
    var pokemon_selccionado by remember { mutableStateOf<Pokemon?>(null) }

    NavHost(navController = controlador_navegacion, startDestination = "Lista_Pokemon"){
        composable("Lista_pokemon"){
            Column(modifier = modificador){
                Column(){
                    Text("Atrapa a los ${controlador_pokemones.pokemones.value.size} Pokemones")
                }

                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    for(pokemon in controlador_pokemones.pokemones.value){
                        Text("POKEMONO: ${pokemon.name}", modifier = Modifier.clickable {
                            pokemon_selccionado = pokemon
                            controlador_navegacion.navigate("pantalla_pokemon")
                        })
                    }
                }
            }
        }
        composable("pantalla_pokemon"){
            PantallaPokemon(modifier = modificador, pokemon = pokemon_selccionado!!)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewPantallaPrincipal(){
    PantallaPrincipal()
}