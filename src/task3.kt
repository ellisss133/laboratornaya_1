fun main() {
    val secret = (0..10).random()
    println("угадай число от 0 до 10")
    while (true) {
        val guess = readln().toInt()
        when {
            guess > secret -> println("много")
            guess < secret -> println("мало")
            else -> {
                println("угадал!")
                break
            }
        }
    }
}
