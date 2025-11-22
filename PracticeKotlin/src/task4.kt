// 4.Напишите программу, которая считывает трехзначное число и разворачивает его.
// Пример Ввода: 214
// Пример Вывода: 412

fun changeThD(x: Int): Int {
    val hundreds = x / 100
    val tens = (x % 100) / 10
    val units = x % 10
    return units * 100 + tens * 10 + hundreds
}

fun main(args: Array<String>) {
    var a: Int
    while (true) {
        try {
            print("Введите трехзначное число: ")
            a = scan.nextInt()
            if (a in 100..999) {
                break
            } else {
                println("Ошибка! Число должно быть трехзначным (100-999).")
            }
        } catch (e: Exception) {
            println("Ошибка! Введите целое число.")
            scan.nextLine()
        }
    }
    val result = changeThD(a)
    println("$result")
}