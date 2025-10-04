package Electronics

class WashingMachine(
    basePrice: Double = 100.0,
    color: String = "White",
    energyConsumption: Char = 'F',
    weight: Double = 5.0,
    val load: Double = 5.0
) : Electrodomestic(basePrice, color, energyConsumption, weight) {

    constructor(load: Double) : this(
        DEFAULT_BASE_PRICE,
        DEFAULT_COLOR,
        DEFAULT_ENERGY_CONSUMPTION,
        DEFAULT_WEIGHT,
        load
    )

    override fun finalPrice(): Double {
        var price = super.finalPrice()
        if (load > 30) {
            price += 50
        }
        return price
    }
}