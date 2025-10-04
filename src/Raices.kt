import kotlin.math.sqrt

class Raices (private val a: Int, private val b: Int, private val c: Int) {

    fun getDiscriminante(): Int = b * b - 4 * a * c

    fun tieneRaices(): Boolean = getDiscriminante() > 0

    fun tieneRaiz(): Boolean = getDiscriminante().toInt() == 0

    fun obtenerRaices(){
        val d = sqrt(getDiscriminante().toDouble())
        val x1 = (-b + d) / (2 * a)
        val x2 = (-b - d) / (2 * a)
        println("x1 = $x1, x2 = $x2")
    }

    fun obtenerRaiz(){
        val x = -b / (2 * a)
        println("Única raíz: x = $x")
    }

    fun calcular(){
        when {
            tieneRaiz() -> obtenerRaiz()
            tieneRaiz() -> obtenerRaiz()

            else -> println("No existen soluciones")
        }
    }
}

fun main() {
    println("Ingrese el valor de a:")
    var a: Int = readln().toInt()
    println("Ingrese el valor de b:")
    var b: Int = readln().toInt()
    println("Ingrese el valor de c:")
    var c: Int = readln().toInt()
    val ecuacion = Raices(a, b, c)
    ecuacion.calcular()

}