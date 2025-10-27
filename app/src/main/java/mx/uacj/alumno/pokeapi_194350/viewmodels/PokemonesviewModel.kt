package mx.uacj.alumno.pokeapi_194350.viewmodels

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import mx.uacj.alumno.pokeapi_194350.modelos.Pokemon
import mx.uacj.alumno.pokeapi_194350.repositorio_api.RepositorioPokemones
import mx.uacj.alumno.pokeapi_194350.repositorio_api.api_conexion.InterfazPokemonAPI
import javax.inject.Inject

@HiltViewModel
class PokemonesViewModel @Inject constructor(
    private val repositorio: RepositorioPokemones,
    private val conexion_server: InterfazPokemonAPI
): ViewModel(){
    private var estado = mutableStateOf("cargando")
    public val pokemones: State<List<Pokemon>> = repositorio.pokemones


    init {
        for(indice_pokemon in 0 .. 1000) {
            /*var pokemon = descargar_pokemon(indice_pokemon)
            if (pokemon.value != null)
            val lista = repositorio.pokemones.value.toMutableStateList()*/
            descargar_pokemon(indice_pokemon)
        }
    }


    fun descargar_pokemon(id: Int){
        var pokemon: Pokemon? = null
        // Funcion para descargar todo de la api.
        viewModelScope.launch {
            //val primer_pokemon = conexion_server.descargar_pokemon(id)
            //log.v("PRIMERA DESCARGA", "Descargando datos de ${primer_pokemon.name}")
            //repositorio.pokemones.value = repositorio.pokemones.getValue()
            pokemon = conexion_server.descargar_pokemon(id)
            //pokemon_cache = mutableStateOf(pokemon_descargado)
            val lista = repositorio.pokemones.value.toMutableStateList()

            if(pokemon != null) {
                lista.add(pokemon!!)
            }

            repositorio.pokemones.value = lista
        //return pokemon
        }
       // Log.v("Lista Pokemones", "La cantidad de elementos es ${repositorio.pokemones.value.size}")

    }
}