fun main() {
    val N = 7

    if (N <= 3 || N % 2 == 0) {
        println("N debe ser un número impar y mayor que 3.")
        return
    }

    val matrix = Array(N) { IntArray(N) }

    var x = N / 2
    var y = N / 2
    var num = 1

    var dx = -1
    var dy = 0

    var steps = 1
    var stepCount = 0
    var turnCount = 0

    while (num <= N * N) {
        matrix[x][y] = num++


        x += dx
        y += dy
        stepCount++

        if (stepCount == steps) {
            val temp = dx
            dx = dy
            dy = -temp

            stepCount = 0
            turnCount++

            if (turnCount == 2) {
                steps++
                turnCount = 0
            }
        }
    }

    println("Matriz en espiral desde el centro (iniciando hacia arriba) para N = $N:")
    for (row in matrix) {
        for (element in row) {
            print(String.format("%3d", element))
        }
        println()
    }
}