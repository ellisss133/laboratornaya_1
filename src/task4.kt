fun isPrime(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}

fun main() {
    print("сколько простых чисел вывести? ")
    val n = readln().toInt()
    var count = 0
    var num = 2
    while (count < n) {
        if (isPrime(num)) {
            println("${count + 1}-е число: $num")
            count++
        }
        num++
    }
}
