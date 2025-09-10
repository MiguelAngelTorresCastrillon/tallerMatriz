//10
fun main() {
    val matriz = arrayOf(
        intArrayOf(3, 4, 2, 5, 1, 3),
        intArrayOf(2, 1, 4, 5, 2, 2),
        intArrayOf(5, 3, 2, 4, 1, 1)
    )

    val m = matriz.size
    val n = matriz[0].size

    for (i in 0 until m)
        println("Promedio estudiante $i: ${matriz[i].average()}")

    for (j in 0 until n) {
        var aprobados = 0
        var suma = 0
        for (i in 0 until m) {
            suma += matriz[i][j]
            if (matriz[i][j] >= 3) aprobados++
        }
        println("Materia $j → Aprobados: $aprobados, Reprobados: ${m - aprobados}, Promedio: ${suma.toDouble() / m}")
    }
}