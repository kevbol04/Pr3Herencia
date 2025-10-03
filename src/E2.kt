import java.util.*

class ClinicaVeterinaria {
    private val animales = mutableListOf<Animal>()
    private val personas = mutableListOf<Persona>()
    private val scanner = Scanner(System.`in`)

    fun menu() {
        var opcion: Int
        do {
            println("\n--- Clinica Veterinaria ---")
            println("1. Añadir un perro")
            println("2. Añadir un gato")
            println("3. Mostrar perros")
            println("4. Mostrar gatos")
            println("5. Salir")
            print("Opcion: ")
            opcion = scanner.nextInt()

            when (opcion) {
                1 -> anadirPerro()
                2 -> anadirGato()
                3 -> mostrarPerros()
                4 -> mostrarGatos()
            }
        } while (opcion != 5)
    }

    private fun seleccionarPropietario(): Persona {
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

    private fun crearPropietario(): Persona {
        println("Introduce el nombre del propietario:")
        val nombre = readln()
        println("Introduce el telefono:")
        val telefono = readln()
        val persona = Persona(nombre, telefono)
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
        val perro = Perro(nombre, edad, propietario, raza, color)
        animales.add(perro)
        println("Perro añadido con exito.")
    }

    private fun anadirGato() {
        println("Nombre del gato:")
        val nombre = readln()
        println("Edad:")
        val edad = scanner.nextInt()
        println("Pelaje:")
        val pelaje = readln()
        println("Numero de vidas:")
        val vidas = scanner.nextInt()

        val propietario = seleccionarPropietario()
        val gato = Gato(nombre, edad, propietario, pelaje, vidas)
        animales.add(gato)
        println("Gato añadido con exito.")
    }

    private fun mostrarPerros() {
        animales.filterIsInstance<Perro>().forEach { it.mostrarInfo() }
    }

    private fun mostrarGatos() {
        animales.filterIsInstance<Gato>().forEach { it.mostrarInfo() }
    }
}

fun main() {
    val clinica = ClinicaVeterinaria()
    clinica.menu()
}
