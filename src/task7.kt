fun sqr(n: Int) = n * n

fun discriminant(a: Int, b: Int, c: Int) = b * b - 4 * a * c

fun rootsNumber(a: Int, b: Int, c: Int): Int {
    val d = discriminant(a, b, c)
    return when {
        d > 0 -> 2
        d == 0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Int, b: Int, c: Int) {
    val d = discriminant(a, b, c)
    when {
        d > 0 -> {
            val x1 = (-b + Math.sqrt(d.toDouble())) / (2.0 * a)
            val x2 = (-b - Math.sqrt(d.toDouble())) / (2.0 * a)
            println("корни: $x1 и $x2")
        }
        d == 0 -> {
            val x = -b / (2.0 * a)
            println("один корень: $x")
        }
        else -> println("корней нет")
    }
}

fun main() {
    print("введите a: ")
    val a = readln().toInt()
    print("введите b: ")
    val b = readln().toInt()
    print("введите c: ")
    val c = readln().toInt()

    println("количество корней: ${rootsNumber(a, b, c)}")
    quadraticRoot(a, b, c)
}