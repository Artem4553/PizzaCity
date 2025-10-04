// PizzaPeter.kt
class PizzaPeter(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), Drink {

    override var coffeeOfferedCount = 0 // Сколько раз предложили кофе
    override var coffeeCount = 0
    override var totalCoffeeRevenue = 0.0

    // Для статистики "кофе к пицце"
    private var neapolitanWithCoffee = 0
    private var romanWithCoffee = 0
    private var sicilianWithCoffee = 0
    private var tyroleanWithCoffee = 0

    override fun drinkSale() {
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")
        coffeeOfferedCount++
        val answer = readln()
        if (answer == "1") {
            println("С вас 200 рублей")
            coffeeCount++
            totalCoffeeRevenue += 200.0

            // Запоминаем, какую пиццу купили с кофе
            when {
                neapolitanPizzaCount > 0 -> neapolitanWithCoffee++
                romanPizzaCount > 0 -> romanWithCoffee++
                sicilianPizzaCount > 0 -> sicilianWithCoffee++
                tyroleanPizzaCount > 0 -> tyroleanWithCoffee++
            }
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Санкт-Петербурге")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
    }

    override fun calculateTotalRevenue(): Double {
        return super.calculateTotalRevenue() + totalCoffeeRevenue
    }

    override fun getCoffeePercentage(): Double {
        return if (coffeeOfferedCount > 0) {
            (coffeeCount.toDouble() / coffeeOfferedCount) * 100
        } else {
            0.0
        }
    }

    override fun getCoffeePizzaStats(): String {
        return "Неаполитанская с кофе: $neapolitanWithCoffee\n" +
                "Римская с кофе: $romanWithCoffee\n" +
                "Сицилийская с кофе: $sicilianWithCoffee\n" +
                "Тирольская с кофе: $tyroleanWithCoffee"
    }
}