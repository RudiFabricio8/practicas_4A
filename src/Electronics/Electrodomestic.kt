package Electronics

open class Electrodomestic (
    val basePrice: Double = 100.0,
    val color: String = "White",
    val energyConsumption: Char = 'F',
    val weight: Double = 5.0
) {
    companion object {
        const val DEFAULT_COLOR = "Blanco"
        const val DEFAULT_ENERGY_CONSUMPTION = 'F'
        const val DEFAULT_BASE_PRICE = 100.0
        const val DEFAULT_WEIGHT = 5.0
    }

constructor (): this(
    DEFAULT_BASE_PRICE,
    DEFAULT_COLOR,
    DEFAULT_ENERGY_CONSUMPTION,
    DEFAULT_WEIGHT
)

    fun checkEnergyConsumption(letter: Char): Char {
        return if (letter in 'A'..'F') letter else DEFAULT_ENERGY_CONSUMPTION
    }

    fun checkColor(inputColor: String): String {
        val validColors = listOf("white", "black", "red", "blue", "gray")
        return if (inputColor in validColors) inputColor else DEFAULT_COLOR
    }

    open fun finalPrice(): Double {
        var price = basePrice

        when (energyConsumption) {
            'A' -> price += 50
            'B' -> price += 40
            'C' -> price += 30
            'D' -> price += 20
            'E' -> price += 10
            'F' -> price += 0
        }

        price += weight * 2

        return price
    }

}

