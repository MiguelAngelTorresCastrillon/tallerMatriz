//20
fun main() {
    val n = 5
    val matriz = Array(n) { IntArray(n) }
    var num = 1
    var top = 0
    var bottom = n - 1
    var left = 0
    var right = n - 1

    while (num <= n * n) {
        for (j in left..right) matriz[top][j] = num++
        for (i in top + 1..bottom) matriz[i][right] = num++
        for (j in right - 1 downTo left) matriz[bottom][j] = num++
        for (i in bottom - 1 downTo top + 1) matriz[i][left] = num++
        top++; bottom--; left++; right--
    }

    matriz.forEach { println(it.joinToString(" ")) }
}