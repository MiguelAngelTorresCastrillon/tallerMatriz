fun main() {
    val N = 7

    if (N <= 3 || N % 2 == 0) {
        println("N debe ser un número impar y mayor que 3.")
        return
    }

    val matrix = Array(N) { IntArray(N) }

    for (i in 0 until N) {
        for (j in 0 until N) {

            if (i == 0 ||
                i == N - 1 ||
                i + j == N - 1) {
                matrix[i][j] = 1
            } else {
                matrix[i][j] = 0
            }
        }
    }

    println("Matriz con forma de 'Z' para N = $N:")
    for (i in 0 until N) {
        for (j in 0 until N) {
            print("${matrix[i][j]} ")
        }
        println()
    }
}