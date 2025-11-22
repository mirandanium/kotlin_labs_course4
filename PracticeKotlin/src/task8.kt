// 8.Считайте 5 слов, введенных через пробел, и выведите их в обратном порядке.
// Пример Ввода: kotlin java scala groovy ceylon
// Пример Вывода: ceylon groovy scala java kotlin

fun changeText(text: String): String = text.split(" ").reversed().joinToString(" ")

fun main(args: Array<String>) {
    println("Введите 5 слов через пробел: ")
    val text = scan.nextLine()
    val result = changeText(text)
    println(result)
}