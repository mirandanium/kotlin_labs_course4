// 10.Напишите программу, которая считывает строку s и заменяет
// символ с индексом 1 на букву F, а предпоследний символ - на букву L.
// Гарантируется, что строка состоит минимум из четырёх символов.
// Пример Ввода 1: Hello!
// Пример Вывода 1: HFllL!
// Пример Ввода 2: kotlin!
// Пример Вывода 2: kFtliL!

fun main(args: Array<String>) {
    var s: String = ""
    while (true) {
        println("Введите строку (минимум 4 символа): ")
        s = scan.nextLine()
        if (s.length >= 4) {
            break
        } else {
            println("Ошибка! Строка должна содержать минимум 4 символа.")
            continue
        }
    }
    val chars = s.toCharArray()
    chars[1] = 'F'
    chars[chars.size - 2] = 'L'
    val result = String(chars)
    println(result)
}
