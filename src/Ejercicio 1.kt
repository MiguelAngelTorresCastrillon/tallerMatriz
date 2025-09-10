fun main() {

    println("Ingrese el número de filas (M):")
    val M = readLine()!!.toInt()
    println("Ingrese el número de columnas (N):")
    val N = readLine()!!.toInt()

    val matriz = Array(M) { IntArray(N) }

    println("Ingrese los elementos de la matriz $M x $N:")
    for (i in 0 until M) {
        for (j in 0 until N) {
            print("Elemento en [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    println("Ingrese el número K por el que multiplicará todos los elementos:")
    val K = readLine()!!.toInt()

    for (i in 0 until M) {
        for (j in 0 until N) {
            matriz[i][j] *= K
        }
    }

    println("Matriz resultante después de multiplicar por $K:")
    for (i in 0 until M) {
        for (j in 0 until N) {
            print("${matriz[i][j]} ")
        }
        println()
    }
}



