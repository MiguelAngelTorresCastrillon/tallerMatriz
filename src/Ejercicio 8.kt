//8
fun main() {
    val matriz = arrayOf(
        intArrayOf(-1, 2, -3),
        intArrayOf(4, -5, 6),
        intArrayOf(-7, 8, 9)
    )

    println("Matriz original:")
    matriz.forEach { println(it.joinToString(" ")) }

    println("Matriz cambiada:")
    for (i in matriz.indices)
        for (j in matriz[i].indices)
            matriz[i][j] = if (matriz[i][j] < 0) 0 else 9

    matriz.forEach { println(it.joinToString(" ")) }
}