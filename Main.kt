import kotlin.system.exitProcess

fun main() {
    val pizzaPeter = PizzaPeter(
        neapolitanPizzaPrice = 175.0, romanPizzaPrice = 241.5,
        sicilianPizzaPrice = 167.5, tyroleanPizzaPrice = 215.0
    )
    val pizzaMoscow = PizzaMoscow(
        neapolitanPizzaPrice = 215.0, romanPizzaPrice = 250.5,
        sicilianPizzaPrice = 180.5, tyroleanPizzaPrice = 240.0
    )

    val pizzaKazan = PizzaKazan(
        neapolitanPizzaPrice = 200.0, romanPizzaPrice = 260.0,
        sicilianPizzaPrice = 190.0, tyroleanPizzaPrice = 230.0,
        sauce1Price = 50.0, sauce2Price = 40.0
    )

    var currentPizzaCity: PizzaCity

    while (true) {
        println("Добрый день! Выберите город:")
        println("1. Москва\n2. Санкт-Петербург\n3. Казань\n\n0. Выход из программы")

        currentPizzaCity = when (readln()) {
            "1" -> pizzaMoscow
            "2" -> pizzaPeter
            "3" -> pizzaKazan
            "0" -> break
            else -> {
                println("ERROR")
                continue
            }
        }

        println("Выберите пиццу:")
        println("1. Неаполитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n4. Тирольская пицца\n\n0. Показать статистику")
        selectPizza(currentPizzaCity)
    }
}

private fun selectPizza(currentPizzaCity: PizzaCity) {
    when (readln()) {
        "1" -> {
            currentPizzaCity.neapolitanPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "2" -> {
            currentPizzaCity.romanPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "3" -> {
            currentPizzaCity.sicilianPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "4" -> {
            currentPizzaCity.tyroleanPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "0" -> {
            showStatistics(currentPizzaCity)
        }
        else -> {
            println("ERROR")
            exitProcess(1)
        }
    }
}

fun selectAddService(currentPizzaCity: PizzaCity) {
    if (currentPizzaCity is CheckPhoto) {
        currentPizzaCity.showCheckPhoto()
    }

    if (currentPizzaCity is Drink) {
        currentPizzaCity.drinkSale()
    }

    if (currentPizzaCity is PizzaKazan){
        (currentPizzaCity as PizzaKazan).offerSauce()
    }
}


fun showStatistics(currentPizzaCity: PizzaCity) {
    println("Статистика:")
    println("Продано пицц:")
    println("  Неаполитанская: ${currentPizzaCity.neapolitanPizzaCount}")
    println("  Римская: ${currentPizzaCity.romanPizzaCount}")
    println("  Сицилийская: ${currentPizzaCity.sicilianPizzaCount}")
    println("  Тирольская: ${currentPizzaCity.tyroleanPizzaCount}")

    println("Общая выручка от пиццы: ${currentPizzaCity.neapolitanPizzaCount * currentPizzaCity.neapolitanPizzaPrice + currentPizzaCity.romanPizzaCount * currentPizzaCity.romanPizzaPrice + currentPizzaCity.sicilianPizzaCount * currentPizzaCity.sicilianPizzaPrice + currentPizzaCity.tyroleanPizzaCount * currentPizzaCity.tyroleanPizzaPrice}")


    if (currentPizzaCity is PizzaMoscow) {
        println("Статистика по чекам:")
        println("  Предложено показать чек: ${(currentPizzaCity as PizzaMoscow).checkPhotoOfferedCount}")
        println("  Чеков показано: ${(currentPizzaCity as PizzaMoscow).checkPhotoCount}")
        println("  Процент показавших чек: ${(currentPizzaCity as PizzaMoscow).getCheckPhotoPercentage()}%")
        println("  Общая скидка по чекам: ${(currentPizzaCity as PizzaMoscow).totalDiscount}")
    }

    if (currentPizzaCity is PizzaKazan) {
        println("Статистика по чекам:")
        println("  Предложено показать чек: ${(currentPizzaCity as PizzaKazan).checkPhotoOfferedCount}")
        println("  Чеков показано: ${(currentPizzaCity as PizzaKazan).checkPhotoCount}")
        println("  Процент показавших чек: ${(currentPizzaCity as PizzaKazan).getCheckPhotoPercentage()}%")
        println("  Общая скидка по чекам: ${(currentPizzaCity as PizzaKazan).totalDiscount}")

        println("Статистика по соусам:")
        println((currentPizzaCity as PizzaKazan).getSauceStatistics())
    }

    if (currentPizzaCity is PizzaPeter) {
        println("Статистика по кофе:")
        println("  Предложено кофе: ${(currentPizzaCity as PizzaPeter).coffeeOfferedCount}")
        println("  Кофе куплено: ${(currentPizzaCity as PizzaPeter).coffeeCount}")
        println("  Процент купивших кофе: ${(currentPizzaCity as PizzaPeter).getCoffeePercentage()}%")
        println("  Выручка от кофе: ${(currentPizzaCity as PizzaPeter).totalCoffeeRevenue}")
        println("Статистика 'кофе к пицце':")
        println((currentPizzaCity as PizzaPeter).getCoffeePizzaStats())
    }

    if (currentPizzaCity is PizzaKazan) {
        println("Статистика по кофе:")
        println("  Предложено кофе: ${(currentPizzaCity as PizzaKazan).coffeeOfferedCount}")
        println("  Кофе куплено: ${(currentPizzaCity as PizzaKazan).coffeeCount}")
        println("  Процент купивших кофе: ${(currentPizzaCity as PizzaKazan).getCoffeePercentage()}%")
        println("  Выручка от кофе: ${(currentPizzaCity as PizzaKazan).totalCoffeeRevenue}")
    }

    println("Общая выручка: ${currentPizzaCity.calculateTotalRevenue()}")
}