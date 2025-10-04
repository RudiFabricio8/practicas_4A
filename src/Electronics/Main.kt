import Electronics.Electrodomestic
import Electronics.WashingMachine
import Electronics.Television


fun main() {
    // Create an array of Electrodomestic objects (10 positions)
    val electrodomestics = arrayOf(
        Electrodomestic(150.0, "Black", 'A', 8.0),
        WashingMachine(200.0, "Blue", 'B', 12.0, 35.0),
        Television(500.0, "Red", 'C', 10.0, 50.0, true),
        Electrodomestic(120.0, "White", 'D', 6.0),
        WashingMachine(250.0, "Gray", 'A', 9.0, 25.0),
        Television(400.0, "Black", 'E', 8.0, 32.0, false),
        Electrodomestic(100.0, "Blue", 'F', 5.0),
        WashingMachine(180.0, "Red", 'C', 7.0, 30.0),
        Television(550.0, "Green", 'A', 9.0, 55.0, true),
        Electrodomestic(130.0, "Gray", 'B', 6.0)
    )

    // Calculate the total price for Electrodomestics, Washing Machines, and Televisions
    var totalElectrodomesticsPrice = 0.0
    var totalWashingMachinesPrice = 0.0
    var totalTelevisionPrice = 0.0

    for (item in electrodomestics) {
        when (item) {
            is WashingMachine -> totalWashingMachinesPrice += item.finalPrice()
            is Television -> totalTelevisionPrice += item.finalPrice()
        }
        totalElectrodomesticsPrice += item.finalPrice()
    }

    // Print the results
    println("Total price of all Electrodomestics: $totalElectrodomesticsPrice")
    println("Total price of all Washing Machines: $totalWashingMachinesPrice")
    println("Total price of all Televisions: $totalTelevisionPrice")
}