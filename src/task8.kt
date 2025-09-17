class ArrayOps(private val arr: Array<Int>) {
    fun sumPositive() = arr.filter { it > 0 }.sum()
    fun product() = arr.reduce { acc, el -> acc * el }
    fun average() = arr.average()
}

fun main() {
    val obj = ArrayOps(arrayOf(1, -2, 3, 4))
    println("сумма положительных = ${obj.sumPositive()}")
    println("произведение = ${obj.product()}")
    println("среднее = ${obj.average()}")
}
