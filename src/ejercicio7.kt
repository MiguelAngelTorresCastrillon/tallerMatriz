import kotlin.random.Random

fun leerMatriz(filas: Int, columnas: Int): Array<IntArray> {
    val matriz = Array(filas) { IntArray(columnas) }
    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            matriz[i][j] = Random.nextInt(1, 10) // Asignando valores aleatorios entre 1 y 10
        }
    }
    return matriz
}

fun mostrarMatriz(matriz: Array<IntArray>) {
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }
}

fun eliminarFila(matriz: Array<IntArray>, x: Int): Array<IntArray> {
    return matriz.filterIndexed { index, _ -> index != x }.map { it.clone() }.toTypedArray()
}

fun eliminarColumna(matriz: Array<IntArray>, y: Int): Array<IntArray> {
    return matriz.map { fila -> fila.filterIndexed { index, _ -> index != y }.toIntArray() }.toTypedArray()
}

fun insertarFila(matriz: Array<IntArray>, x: Int, nuevaFila: IntArray): Array<IntArray> {
    return matriz.sliceArray(0 until x) + arrayOf(nuevaFila) + matriz.sliceArray(x until matriz.size)
}

fun insertarColumna(matriz: Array<IntArray>, y: Int, nuevaColumna: IntArray): Array<IntArray> {
    return matriz.mapIndexed { i, fila ->

        if (y in 0 until fila.size) {
            fila.sliceArray(0 until y) + intArrayOf(nuevaColumna[i]) + fila.sliceArray(y until fila.size)
        } else {
            fila + intArrayOf(nuevaColumna[i])
        }
    }.toTypedArray()
}




fun main() {
    println("Ingrese el número de filas (N):")
    val filas = readLine()!!.toInt()
    println("Ingrese el número de columnas (M):")
    val columnas = readLine()!!.toInt()

    val matriz = leerMatriz(filas, columnas)
    println("\nMatriz original:")
    mostrarMatriz(matriz)

    println("\nIngrese la fila a eliminar (0 a ${filas - 1}):")
    var x = readLine()!!.toInt()
    while (x !in 0 until filas) {
        println("Fila inválida. Ingrese un número entre 0 y ${filas - 1}:")
        x = readLine()!!.toInt()
    }

    val matrizSinFila = eliminarFila(matriz, x)
    println("\nMatriz después de eliminar la fila $x:")
    mostrarMatriz(matrizSinFila)

    println("\nIngrese la columna a eliminar (0 a ${columnas - 1}):")
    var y = readLine()!!.toInt()
    while (y !in 0 until columnas) {
        println("Columna inválida. Ingrese un número entre 0 y ${columnas - 1}:")
        y = readLine()!!.toInt()
    }

    val matrizSinColumna = eliminarColumna(matrizSinFila, y)
    println("\nMatriz después de eliminar la columna $y:")
    mostrarMatriz(matrizSinColumna)

    println("\nIngrese la fila a insertar en la posición $x (debe tener ${columnas} elementos):")
    val nuevaFila = readLine()!!.split(" ").map { it.toInt() }.toIntArray()
    val matrizConFila = insertarFila(matrizSinColumna, x, nuevaFila)
    println("\nMatriz después de insertar la nueva fila:")
    mostrarMatriz(matrizConFila)

    println("\nIngrese la columna a insertar en la posición $y (debe tener ${filas} elementos):")
    val nuevaColumna = readLine()!!.split(" ").map { it.toInt() }.toIntArray()
    val matrizConColumna = insertarColumna(matrizConFila, y, nuevaColumna)
    println("\nMatriz después de insertar la nueva columna:")
    mostrarMatriz(matrizConColumna)
}
