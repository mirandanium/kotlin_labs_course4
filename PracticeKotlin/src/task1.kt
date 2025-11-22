// 1.Напишите программу, которая считывает целое число, делит его на 10 и выводит получившееся частное.
// Пример Ввода: 2
// Пример Вывода: 0

fun main(args: Array<String>) {
    var num: Int
    while (true) {
        try {
            println("Введите целое число.")
            num = scan.nextInt()
            break
        } catch (e: Exception) {
            println("Ошибка! Введите целые числа.")
            scan.nextLine()
        }
    }
    val res = num / 10
    println("$num/10 = $res")
}