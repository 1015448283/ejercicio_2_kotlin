data class Tarea(
    val descripcion: String,
    var completada: Boolean = false
)
class GestorTareas {
    private val tareas = mutableListOf<Tarea>()

    fun agregarTarea(descripcion: String) {
        tareas.add(Tarea(descripcion))
        println("Tarea agregada correctamente.")
    }

    fun verTareas() {
        if (tareas.isEmpty()) {
            println("No hay tareas registradas.")
        } else {
            tareas.forEachIndexed { index, tarea ->
                val estado = if (tarea.completada) "✔" else "✘"
                println("$index. ${tarea.descripcion} [$estado]")
            }
        }
    }

    fun marcarComoCompletada(indice: Int) {
        if (indice in tareas.indices) {
            tareas[indice].completada = true
            println("Tarea marcada como completada.")
        } else {
            println("Índice inválido.")
        }
    }
}
fun main() {
    val gestor = GestorTareas()
    var opcion: Int?

    do {
        println("\n--- MENÚ ---")
        println("1. Agregar tarea")
        println("2. Ver tareas")
        println("3. Marcar tarea como completada")
        println("0. Salir")
        print("Elige una opción: ")

        opcion = readLine()?.toIntOrNull()

        when (opcion) {
            1 -> {
                print("Descripción: ")
                val desc = readLine()
                if (!desc.isNullOrEmpty()) {
                    gestor.agregarTarea(desc)
                }
            }
            2 -> gestor.verTareas()
            3 -> {
                print("Índice de la tarea: ")
                val index = readLine()?.toIntOrNull()
                if (index != null) {
                    gestor.marcarComoCompletada(index)
                }
            }
            0 -> println("Saliendo...")
            else -> println("Opción inválida")
        }

    } while (opcion != 0)
}