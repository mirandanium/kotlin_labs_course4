// 6.Напишите программу, которая считывает число от 1000 до 9999, разворачивает его и выводит без ведущих нулей:
// 1300 → 0031 → 31
// Пример Ввода 1: 1234
// Пример Вывода 1: 4321
// Пример Ввода 2: 1000
// Пример Вывода 2: 1

fun changeFD(x: Int): Int {
    val thousands = x / 1000
    val hundreds = (x % 1000) / 100
    val tens = (x % 100) / 10
    val units = x % 10
    return units * 1000 + tens * 100 + hundreds * 10 + thousands
}

fun main(args: Array<String>) {
    var a: Int
    while (true) {
        try {
            print("Введите четырехзначное число: ")
            a = scan.nextInt()
            if (a in 1000..9999) {
                break
            } else {
                println("Ошибка! Число должно быть четырехзначное (1000-9999).")
            }
        } catch (e: Exception) {
            println("Ошибка! Введите целое число.")
            scan.nextLine()
        }
    }
    val result = changeFD(a)
    println("$result")
}