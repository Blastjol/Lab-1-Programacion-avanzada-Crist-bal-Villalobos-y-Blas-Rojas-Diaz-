data class Empleado (
    val rut: String,
    val nombre: String,
    val SueldoBase: Int,
    val direccion: Direccion,
    val afp: AFP,
    val bonosImponibles: Double = 0.0,
    val bonosNoImponibles: Double = 0.0
)