fun main() {
    var count = 0
    var sum = 0
    while (true) {
        print("введите число (0 для выхода): ")
        val num = readln().toInt()
        if (num == 0) break
        sum += num
        count++
    }
    val avg = if (count > 0) sum.toDouble() / count else 0.0
    println("количество: $count, сумма: $sum, среднее: $avg")
}
