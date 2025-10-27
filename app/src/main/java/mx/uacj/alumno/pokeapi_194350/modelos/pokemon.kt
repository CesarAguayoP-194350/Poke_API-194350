package mx.uacj.alumno.pokeapi_194350.modelos

data class Pokemon(
    val id: Int,
    val name: String,
    val types: List<Tipos>,
    val base_experience: Int,
    val height: Int,
    val is_default: Boolean,
    val order: Int,
    val weight: Int,
    val abilities: List<Habilidad>,

    val sprites: Sprite,

    val cries: Aullido,
    val stats: List<EstadisticaBase>
)