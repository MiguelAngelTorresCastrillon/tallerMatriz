// Definir constantes para los pagos
const val PAGO_HORA_NORMAL = 2350
const val PAGO_HORA_SOBRE_TIEMPO = 3500

// Definir una clase para almacenar la información de cada empleado
data class Empleado(
    val codigo: Int,
    val horasNormales: Int,
    val horasSobreTiempo: Int
)

fun calcularSueldo(horasNormales: Int, horasSobreTiempo: Int): Triple<Int, Int, Int> {
    val sueldoNormal = horasNormales * PAGO_HORA_NORMAL
    val sueldoSobreTiempo = horasSobreTiempo * PAGO_HORA_SOBRE_TIEMPO
    val sueldoTotal = sueldoNormal + sueldoSobreTiempo
    return Triple(sueldoNormal, sueldoSobreTiempo, sueldoTotal)
}

fun obtenerInformacionEmpleados(): List<Empleado> {
    val empleados = mutableListOf<Empleado>()
    print("Ingrese el número de empleados: ")
    val numEmpleados = readLine()!!.toInt()

    for (i in 1..numEmpleados) {
        println("\nEmpleado $i")
        print("Código del empleado (entre 1 y 100): ")
        val codigo = readLine()!!.toInt()
        print("Horas trabajadas en horario normal: ")
        val horasNormales = readLine()!!.toInt()
        print("Horas trabajadas en sobre tiempo: ")
        val horasSobreTiempo = readLine()!!.toInt()

        empleados.add(Empleado(codigo, horasNormales, horasSobreTiempo))
    }

    return empleados
}

fun imprimirInforme(empleados: List<Empleado>) {
    println("\nINFORME DE SUELDOS DE EMPLEADOS:")
    println("%-10s%-15s%-20s%-15s%-15s%-15s".format("Código", "Horas Normales", "$ Horas Normales", "Horas Sobret.", "$ Sobret.", "Total $"))
    println("=".repeat(90))

    for (empleado in empleados) {
        val (codigo, horasNormales, horasSobreTiempo) = empleado
        val (sueldoNormal, sueldoSobreTiempo, sueldoTotal) = calcularSueldo(horasNormales, horasSobreTiempo)

        println("%-10d%-15d%-20d%-15d%-15d%-15d".format(codigo, horasNormales, sueldoNormal, horasSobreTiempo, sueldoSobreTiempo, sueldoTotal))
    }
}

fun main() {
    val empleados = obtenerInformacionEmpleados()
    imprimirInforme(empleados)
}
