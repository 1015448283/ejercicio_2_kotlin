fun generarFibonacci(n: Int): List<Int> {
    val lista = mutableListOf<Int>()

    var a = 0
    var b = 1

    for (i in 1..n) {
        lista.add(a)
        val siguiente = a + b
        a = b
        b = siguiente
    }

    return lista
}

fun main() {
    val fibonacci = generarFibonacci(20)
    println("Primeros 20 números de Fibonacci:")
    println(fibonacci)
}