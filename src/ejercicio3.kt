fun main() {
    println("Ingrese el número de filas (A):")
    val A = readLine()?.toIntOrNull() ?: run {
        println("Entrada no válida. Debe ingresar un número entero.")
        return
    }
    println("Ingrese el número de columnas (B):")
    val B = readLine()?.toIntOrNull() ?: run {
        println("Entrada no válida. Debe ingresar un número entero.")
        return
    }

    val matriz = Array(A) { IntArray(B) }

    println("Ingrese los elementos de la matriz $A x $B:")
    for (i in 0 until A) {
        for (j in 0 until B) {
            print("Elemento en [$i][$j]: ")
            val valor = readLine()?.toIntOrNull()
            if (valor == null) {
                println("Entrada no válida para el elemento [$i][$j]. Debe ingresar un número entero.")
                return
            }
            matriz[i][j] = valor
        }
    }

    val transpuesta = Array(B) { IntArray(A) }
    for (i in 0 until A) {
        for (j in 0 until B) {
            transpuesta[j][i] = matriz[i][j]
        }
    }

    println("Matriz original:")
    for (i in 0 until A) {
        for (j in 0 until B) {
            print("${matriz[i][j]} ")
        }
        println()
    }

    println("Matriz transpuesta:")
    for (i in 0 until B) {
        for (j in 0 until A) {
            print("${transpuesta[i][j]} ")
        }
        println()
    }
}