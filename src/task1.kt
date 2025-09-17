fun main() {
    print("введите число: ")
    val input = readln()
    // через строки
    val sum1 = input.first().digitToInt() + input.last().digitToInt()
    println("сумма (через строки) = $sum1")

    // через математику
    val num = input.toInt()
    val last = num % 10
    var first = num
    while (first >= 10) {
        first /= 10
    }
    val sum2 = first + last
    println("сумма (через математику) = $sum2")
}