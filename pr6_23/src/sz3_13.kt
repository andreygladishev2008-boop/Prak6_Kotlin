fun main() {
    try {
        var num1: Int
        print("Введите оличество двоек: ")
        num1 = readln()!!.toInt()
        var num2: Int
        print("Введите оличество троек: ")
        num2 = readln()!!.toInt()
        var num3: Int
        print("Введите оличество четверок: ")
        num3 = readln()!!.toInt()
        var num4: Int
        print("Введите оличество пятерок: ")
        num4 = readln()!!.toInt()
        var num: Double
        var sum: Int = 0;
        num = (num1*2.0+num2*3.0+num3*4.0+num4*5.0)/(num1+num2+num3+num4)
        when {
            2 > num -> sum = num1+num2+num3+num4
            3 > num -> sum = num2+num3+num4
            4 > num -> sum = num3+num4
            5 > num -> sum = num4
        }
        println("Количество учеников чьи оценки превышают средний балл ($num): $sum")
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода")
    }
}