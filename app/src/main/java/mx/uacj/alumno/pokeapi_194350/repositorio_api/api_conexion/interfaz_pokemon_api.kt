package mx.uacj.alumno.pokeapi_194350.repositorio_api.api_conexion

import mx.uacj.alumno.pokeapi_194350.modelos.Pokemon
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface InterfazPokemonAPI{
    ///@POST("/pokemon")

    @GET("pokemon/{id}")
    suspend fun descargar_pokemon(@Path("id") id: Int): Pokemon
}