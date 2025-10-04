package Electronics

class Television(
    basePrice: Double = 100.0,
    color: String = "White",
    energyConsumption: Char = 'F',
    weight: Double = 5.0,
    val resolution: Double = 20.0,
    val hasTDT: Boolean = false
) : Electrodomestic(basePrice, color, energyConsumption, weight) {

    constructor(resolution: Double, hasTDT: Boolean) : this(
        DEFAULT_BASE_PRICE,
        DEFAULT_COLOR,
        DEFAULT_ENERGY_CONSUMPTION,
        DEFAULT_WEIGHT,
        resolution,
        hasTDT
    )

    override fun finalPrice(): Double {
        var price = super.finalPrice()
        if (resolution > 40) {
            price *= 1.3
        }
        if (hasTDT) {
            price += 50
        }
        return price
    }
}