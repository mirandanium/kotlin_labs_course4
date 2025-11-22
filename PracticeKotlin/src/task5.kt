// 5.Напишите программу, которая считывает два 3-разрядные числа и складывает 1-й и 3-й разряд каждого из них.
// Например, если введены числа 191 и 292, ответом будет число 6 (1+1+2+2=6).
// Пример Ввода: 499 312
// Пример Вывода: 18

fun extractDigits(x: Int): Int {
    val hundreds = x / 100
    val units = x % 10
    return hundreds + units
}

fun main(args: Array<String>) {
    var numA: Int
    var numB: Int
    while (true) {
        try {
            println("Введите 2 трехзначных числа.")
            numA = scan.nextInt()
            numB = scan.nextInt()
            if (numA or numB in 100..999) {
                break
            } else {
                println("Ошибка! Число должно быть трехзначным (100-999).")
            }
        } catch (e: Exception) {
            println("Ошибка! Введите целое число.")
            scan.nextLine()
        }
    }
    val result = extractDigits(numA) + extractDigits(numB)
    println("Сумма 1-ых и 3-их разрядов двух чисел: $result")
}
