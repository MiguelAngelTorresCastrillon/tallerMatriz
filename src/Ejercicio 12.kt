//12
fun main() {
    val n = 5
    val matriz = Array(n) { IntArray(n) }
    var num = 1
    for (i in 0 until n) {
        for (j in 0 until n) {
            matriz[i][j] = num++
        }
    }
    matriz.forEach { println(it.joinToString(" ")) }
}