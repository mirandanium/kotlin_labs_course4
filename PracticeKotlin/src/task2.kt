// 2.Напишите программу, которая считывает целые числа 𝑎 и b и находит значение выражения: 5(𝑏−𝑎)
// Пример Ввода: 1 3
// Пример Вывода: 10

val scan = java.util.Scanner(System.`in`)
fun main(args: Array<String>) {
    var a: Int
    var b: Int
    while (true) {
        try {
            println("Введите 2 значения через пробел.")
            a = scan.nextInt()
            b = scan.nextInt()
            break
        } catch (e: Exception) {
            println("Ошибка! Введите целые числа.")
            scan.nextLine()
        }
    }
    val result = 5 * (b - a)
    println("5($b-$a) = $result")
}