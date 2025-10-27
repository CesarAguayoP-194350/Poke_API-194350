package mx.uacj.alumno.pokeapi_194350.repositorio_api

import androidx.collection.emptyIntList
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import mx.uacj.alumno.pokeapi_194350.modelos.Pokemon
import java.util.Collections.emptyList

class AlmacenDatosPokemon(
    override val pokemones: MutableState<List<Pokemon>> = mutableStateOf(emptyList<Pokemon>())
) :RepositorioPokemones{
}


interface RepositorioPokemones{
    val pokemones: MutableState<List<Pokemon>>
}
