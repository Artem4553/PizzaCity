// Drink.kt
interface Drink {
    var coffeeOfferedCount: Int
    var coffeeCount: Int
    var totalCoffeeRevenue: Double

    fun drinkSale()
    fun getCoffeePercentage(): Double
    fun getCoffeePizzaStats(): String
}