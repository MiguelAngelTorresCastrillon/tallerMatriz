//14
fun main() {
    val n = 5
    require(n % 2 == 1 && n > 3) { "N debe ser impar y mayor que 3" }

    val matriz = Array(n) { IntArray(n) }
    var num = 0
    for (j in 0 until n) {
        for (i in 0 until n) {
            matriz[i][j] = num++
        }
    }

    println("Matriz 14:")
    matriz.forEach { println(it.joinToString(" ")) }
}