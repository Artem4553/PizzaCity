abstract class PizzaCity(
    public val neapolitanPizzaPrice: Double,
    public val romanPizzaPrice: Double,
    public val sicilianPizzaPrice: Double,
    public val tyroleanPizzaPrice: Double
) {
    var neapolitanPizzaCount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0

    abstract fun neapolitanPizzaSale()
    abstract fun romanPizzaSale()
    abstract fun sicilianPizzaSale()
    abstract fun tyroleanPizzaSale()

    open fun calculateTotalRevenue(): Double {
        val pizzaRevenue = neapolitanPizzaCount * neapolitanPizzaPrice +
                romanPizzaCount * romanPizzaPrice +
                sicilianPizzaCount * sicilianPizzaPrice +
                tyroleanPizzaCount * tyroleanPizzaPrice
        return pizzaRevenue
    }
}
