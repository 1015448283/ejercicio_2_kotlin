fun main() {
    println("¿Cuántos números deseas ingresar?")
    val cantidad = readLine()?.toIntOrNull()//aqui se lee el numero ingresado por teclado

    if (cantidad != null && cantidad > 0) {
        val numeros = mutableListOf<Double>()

        for (i in 1..cantidad) {
            print("Ingresa el número $i: ")
            val num = readLine()?.toDoubleOrNull()

            if (num != null) {
                numeros.add(num)
            } else {
                println("Entrada inválida. Intenta de nuevo.")
                return
            }
        }

        val suma = numeros.sum()
        val promedio = suma / numeros.size

        println("Números ingresados: $numeros")
        println("Promedio: $promedio")

    } else {
        println("Cantidad inválida.")
    }
}