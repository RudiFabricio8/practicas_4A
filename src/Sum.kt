class Sum {

    fun sumFor(number: Int) {
        var sum = 0
        for (i in 1..number) {
            sum += i
        }
        println("La sumatoria de $number con for es $sum")
    }

    fun sumWhile(number: Int) {
        var sum = 0
        var i = 1
        while (i <= number) {
            sum += i
            i++
        }
        println("El factorial de $number con while es $sum")
    }
}

fun main() {
    print("Ingresa un número: ")
    val number = readln().toInt()

    val c = Sum()
    c.sumFor(number)
    c.sumWhile(number)
}
