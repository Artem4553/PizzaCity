class PizzaKazan(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double,
    val sauce1Price: Double,
    val sauce2Price: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto, Drink {

    override var checkPhotoOfferedCount = 0
    override var checkPhotoCount = 0
    override var totalDiscount = 0.0

    // Для соусов:
    private var sauce1Count = 0
    private var sauce2Count = 0
    private var totalSauce1Revenue = 0.0
    private var totalSauce2Revenue = 0.0

    override var coffeeOfferedCount = 0 // Сколько раз предложили кофе
    override var coffeeCount = 0
    override var totalCoffeeRevenue = 0.0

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

    override fun drinkSale() {
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")
        coffeeOfferedCount++ // Увеличиваем счетчик предложений
        val answer = readln()
        if (answer == "1") {
            println("С вас 200 рублей")
            coffeeCount++
            totalCoffeeRevenue += 200.0
        }
    }

    fun offerSauce() {
        println("Какой соус вы желаете к пицце?")
        println("1. Сырный соус (Цена: $sauce1Price)")
        println("2. Томатный соус (Цена: $sauce2Price)")
        println("0. Отказаться от соуса")

        when (readln()) {
            "1" -> {
                sauce1Count++
                totalSauce1Revenue += sauce1Price
                println("Вы выбрали сырный соус.")
            }
            "2" -> {
                sauce2Count++
                totalSauce2Revenue += sauce2Price
                println("Вы выбрали томатный соус.")
            }
            "0" -> println("Вы отказались от соуса.")
            else -> println("Неверный ввод.")
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Казани")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Казани")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Казани")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Казани")
    }

    override fun calculateTotalRevenue(): Double {
        return super.calculateTotalRevenue() - totalDiscount + totalSauce1Revenue + totalSauce2Revenue + totalCoffeeRevenue
    }

    fun getSauceStatistics(): String {
        return "Сырный соус: $sauce1Count (Выручка: $totalSauce1Revenue)\n" +
                "Томатный соус: $sauce2Count (Выручка: $totalSauce2Revenue)"
    }

    override fun getCheckPhotoPercentage(): Double {
        return if (checkPhotoOfferedCount > 0) {
            (checkPhotoCount.toDouble() / checkPhotoOfferedCount) * 100
        } else {
            0.0
        }
    }

    override fun getCoffeePercentage(): Double {
        return if (coffeeOfferedCount > 0) {
            (coffeeCount.toDouble() / coffeeOfferedCount) * 100
        } else {
            0.0
        }
    }

    // Добавьте реализацию метода getCoffeePizzaStats()
    override fun getCoffeePizzaStats(): String {
        return "Статистика 'кофе к пицце' недоступна для Казани."
    }
}