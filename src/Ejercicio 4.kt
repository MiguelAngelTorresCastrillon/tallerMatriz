//4
fun main() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )

    val n = matriz.size
    val m = matriz[0].size

    println("¿Es cuadrada?: ${if (n == m) "Sí" else "No"}")

    var sumaTotal = 0
    for (fila in matriz) for (valor in fila) sumaTotal += valor
    println("Promedio total: ${sumaTotal.toDouble() / (n * m)}")

    for (i in 0 until n) println("Promedio fila $i: ${matriz[i].average()}")

    for (j in 0 until m) {
        var sumaCol = 0
        for (i in 0 until n) sumaCol += matriz[i][j]
        println("Promedio columna $j: ${sumaCol.toDouble() / n}")
    }
}