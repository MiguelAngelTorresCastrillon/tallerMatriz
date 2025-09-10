//6
fun main() {
    val matrizA = arrayOf(
        intArrayOf(1, 2),
        intArrayOf(3, 4)
    )
    val matrizB = arrayOf(
        intArrayOf(5, 6),
        intArrayOf(7, 8)
    )

    val n = matrizA.size
    val m = matrizA[0].size

    // Suma
    val suma = Array(n) { IntArray(m) }
    for (i in 0 until n) for (j in 0 until m) suma[i][j] = matrizA[i][j] + matrizB[i][j]
    println("Matriz suma:")
    suma.forEach { println(it.joinToString(" ")) }

    // Producto
    if (matrizA[0].size == matrizB.size) {
        val producto = Array(n) { IntArray(matrizB[0].size) }
        for (i in 0 until n)
            for (j in 0 until matrizB[0].size)
                for (k in 0 until m)
                    producto[i][j] += matrizA[i][k] * matrizB[k][j]

        println("Matriz producto:")
        producto.forEach { println(it.joinToString(" ")) }
    } else {
        println("No se puede multiplicar, dimensiones incompatibles.")
    }
}