fun factorial(n: Int): Long {//multiplica todos los numeros desde 1 hasta n
    var resultado = 1L //se usa long por que el resultado crece muy rapido
    for (i in 1..n) {
        resultado *= i
    }
    return resultado
}

fun main() {
    print("Ingresa un número: ")
    val numero = readLine()?.toIntOrNull()//Evita errores si el usuario ingresa un dato invalido

    if (numero != null && numero >= 0) {
        val resultado = factorial(numero)
        println("El factorial de $numero es: $resultado")
    } else {
        println("Por favor ingresa un número válido (entero positivo).")
    }
}