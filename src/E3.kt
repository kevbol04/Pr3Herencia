import java.util.*

class Persona2(
    val nombre: String,
    val telefono: String
) {
    val animales = mutableListOf<Animal>()

    fun mostrarInfo() {
        println("Propietario: $nombre, Tel: $telefono")
        animales.forEach { animal ->
            when (animal) {
                is Perro -> animal.mostrarInfo()
                is Gato -> animal.mostrarInfo()
            }
        }
    }
}

class ClinicaVeterinaria2 {
    private val personas = mutableListOf<Persona2>()
    private val scanner = Scanner(System.`in`)

    fun menu() {
        var opcion: Int
        do {
            println("\n--- Clinica Veterinaria ---")
            println("1. Añadir un perro a un propietario")
            println("2. Añadir un gato a un propietario")
            println("3. Mostrar propietarios y sus animales")
            println("4. Salir")
            print("Opcion: ")
            opcion = scanner.nextInt()

            when (opcion) {
                1 -> anadirPerro()
                2 -> anadirGato()
                3 -> mostrarTodo()
            }
        } while (opcion != 4)
    }

    private fun seleccionarPropietario(): Persona2 {
        if (personas.isEmpty()) {
            println("No hay propietarios. Vamos a crear uno nuevo.")
            return crearPropietario()
        }
        println("Seleccione propietario:")
        personas.forEachIndexed { index, persona -> println("${index + 1}. ${persona.nombre}") }
        val opcion = scanner.nextInt()
        return if (opcion in 1..personas.size) {
            personas[opcion - 1]
        } else {
            crearPropietario()
        }
    }

    private fun crearPropietario(): Persona2 {
        println("Introduce el nombre del propietario:")
        val nombre = readln()
        println("Introduce el telefono:")
        val telefono = readln()
        val persona = Persona2(nombre, telefono)
        personas.add(persona)
        return persona
    }

    private fun anadirPerro() {
        println("Nombre del perro:")
        val nombre = readln()
        println("Edad:")
        val edad = scanner.nextInt()
        println("Raza:")
        val raza = readln()
        println("Color:")
        val color = readln()

        val propietario = seleccionarPropietario()
        val perro = Perro(nombre, edad, Persona(propietario.nombre, propietario.telefono), raza, color)
        propietario.animales.add(perro)
        println("Perro añadido con exito.")
    }

    private fun anadirGato() {
        println("Nombre del gato:")
        val nombre = readln()
        println("Edad:")
        val edad = scanner.nextInt()
        println("Pelaje:")
        val pelaje = readln()
        println("Número de vidas:")
        val vidas = scanner.nextInt()

        val propietario = seleccionarPropietario()
        val gato = Gato(nombre, edad, Persona(propietario.nombre, propietario.telefono), pelaje, vidas)
        propietario.animales.add(gato)
        println("Gato añadido con exito.")
    }

    private fun mostrarTodo() {
        personas.forEach { it.mostrarInfo() }
    }
}

fun main() {
    val clinica = ClinicaVeterinaria2()
    clinica.menu()
}
