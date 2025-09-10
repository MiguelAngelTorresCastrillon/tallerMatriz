//2
fun main() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6),
        intArrayOf(7, 8, 9)
    )

    println("Diagonal principal:")
    for (i in matriz.indices) print("${matriz[i][i]} ")
    println()

    println("Diagonal secundaria:")
    for (i in matriz.indices) print("${matriz[i][matriz.size - i - 1]} ")
    println()

    println("Triangular superior:")
    for (i in matriz.indices) {
        for (j in i until matriz.size) print("${matriz[i][j]} ")
    }
    println()

    println("Triangular inferior:")
    for (i in matriz.indices) {
        for (j in 0..i) print("${matriz[i][j]} ")
    }
    println()
}