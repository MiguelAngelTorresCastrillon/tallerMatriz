fun main() {
    val N = 7

    if (N <= 3 || N % 2 == 0) {
        println("N debe ser un número impar y mayor que 3.")
        return
    }

    val matrix = Array(N) { IntArray(N) }
    var num = 1

    for (k in 0 until 2 * N - 1) {
        if (k % 2 == 0) {
            val startI = if (k < N) k else N - 1
            val startJ = if (k < N) 0 else k - (N - 1)

            var i = startI
            var j = startJ

            while (i >= 0 && j < N && i + j == k) {
                matrix[i][j] = num++
                i--
                j++
            }
        } else {

            val startI = if (k < N) 0 else k - (N - 1)
            val startJ = if (k < N) k else N - 1

            var i = startI
            var j = startJ

            while (i < N && j >= 0 && i + j == k) {
                matrix[i][j] = num++
                i++
                j--
            }
        }
    }

    println("Matriz para N = $N:")
    for (row in matrix) {
        for (element in row) {
            print(String.format("%3d", element))
        }
        println()
    }
}