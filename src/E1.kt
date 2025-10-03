open class Animal(
    val nombre: String,
    val edad: Int,
    val propietario: Persona
)

class Persona(
    val nombre: String,
    val telefono: String
)

class Perro(
    nombre: String,
    edad: Int,
    propietario: Persona,
    val raza: String,
    val color: String
) : Animal(nombre, edad, propietario) {
    fun mostrarInfo() {
        println("Perro: $nombre, Edad: $edad, Raza: $raza, Color: $color, Propietario: ${propietario.nombre}")
    }
}

class Gato(
    nombre: String,
    edad: Int,
    propietario: Persona,
    val pelaje: String,
    vidas: Int
) : Animal(nombre, edad, propietario) {
    var numeroVidas: Int = vidas
        set(value) {
            field = when {
                value > 7 -> 7
                value < 0 -> 0
                else -> value
            }
        }

    init {
        numeroVidas = vidas
    }

    fun mostrarInfo() {
        println("Gato: $nombre, Edad: $edad, Pelaje: $pelaje, Vidas: $numeroVidas, Propietario: ${propietario.nombre}")
    }
}

fun main() {
    val persona = Persona("Carlos", "612345678")

    val perro = Perro("Firulais", 5, persona, "Labrador", "Marrón")
    val gato = Gato("Michi", 3, persona, "Corto", 9)

    perro.mostrarInfo()
    gato.mostrarInfo()
    println("Propietario: ${persona.nombre}, Telefono: ${persona.telefono}")
}
