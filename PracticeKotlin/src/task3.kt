// 3.Напишите программу, которая считывает два числа и выводит их в обратном порядке через пробел.
// Пример Ввода: 29 6
// Пример Вывода: 6 29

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
    println("$b $a")
}