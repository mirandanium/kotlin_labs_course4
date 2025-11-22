// 9.Напишите программу, которая считывает строку и выводит её сначала в верхнем регистре, а потом - в нижнем через пробел.
// Пример Ввода: Hello
// Пример Вывода: HELLO hello

fun main(args: Array<String>) {
    println("Введите строку: ")
    val text = scan.nextLine()
    val upperCaseText = text.uppercase()
    val lowerCaseText = text.lowercase()
    println("$upperCaseText $lowerCaseText")
}