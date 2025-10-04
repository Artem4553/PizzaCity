class PizzaMoscow(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto {

    override var checkPhotoOfferedCount = 0
    override var checkPhotoCount = 0
    override var totalDiscount = 0.0

    override fun showCheckPhoto() {
        println("У вас есть фотография чека?")
        println("1. Да\n2. Нет")
        checkPhotoOfferedCount++
        val answer = readln()
        if (answer == "1") {
            println("Вам будет скидка 50 рублей с покупки")
            checkPhotoCount++
            totalDiscount += 50.0
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Москве")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Москве")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Москве")
    }

    override fun calculateTotalRevenue(): Double {
        return super.calculateTotalRevenue() - totalDiscount
    }

    override fun getCheckPhotoPercentage(): Double {
        return if (checkPhotoOfferedCount > 0) {
            (checkPhotoCount.toDouble() / checkPhotoOfferedCount) * 100
        } else {
            0.0
        }
    }
}

