fun main() {
    try {
        var num: Double
        print("Введите число: ")
        num = readln()!!.toDouble()
        var Us1 = ""
        var Us2 = ""
        var Us3 = ""
        when {
            num < 0 -> Us1 = "Отрицательное"
            num > 0 -> Us1 = "Положительное"
        }
        when {
            num % 2 == 0.0 -> Us2 = " четное"
            num % 2 != 0.0 -> Us2 = " нечетное"
        }
        when {
            num == 0.0 -> Us3 = "Нулевое"
        }
        println("Число $num: $Us1$Us2$Us3 число")
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода")
    }
}