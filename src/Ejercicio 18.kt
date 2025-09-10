//18
fun main() {
    val n = 5
    require(n % 2 == 1 && n > 3) { "N debe ser impar y mayor que 3" }

    val matriz = Array(n) { IntArray(n) }
    var num = 1

    for (s in 0 until 2 * n - 1) {
        val inicio = if (s < n) 0 else s - n + 1
        val fin = if (s < n) s else n - 1
        for (i in inicio..fin) {
            val j = s - i
            matriz[i][j] = num++
        }
    }

    println("Matriz 18:")
    matriz.forEach { println(it.joinToString(" ")) }
}