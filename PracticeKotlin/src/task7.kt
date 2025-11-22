// 7.Напишите программу, которая считывает строку и печатает её 3 раза через пробел.
// Пример Ввода: Hello!
// Пример Вывода: Hello! Hello! Hello!

fun main(args: Array<String>) {
    println("Введите строку: ")
    val inputString = scan.nextLine()
    println("$inputString $inputString $inputString")
}
