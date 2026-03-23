open class PPersona(val nombre: String, val edad: Int)

class Estudiante(nombre: String, edad: Int, val calificacion: Double)
    : PPersona(nombre, edad)

fun main() {
    val estudiante = Estudiante("Juan", 20, 4.5)
    println("Nombre: ${estudiante.nombre}")
    println("Edad: ${estudiante.edad}")
    println("Calificación: ${estudiante.calificacion}")
}