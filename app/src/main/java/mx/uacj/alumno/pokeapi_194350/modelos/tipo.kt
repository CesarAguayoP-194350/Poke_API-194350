package mx.uacj.alumno.pokeapi_194350.modelos

data class Tipo(
    val name: String,
    val url: String
)

data class Tipos(
    val slot: Int,
    val type: Tipo
)