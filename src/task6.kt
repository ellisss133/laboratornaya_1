fun main() {
    val arr = arrayOf(2, 4, 6, 3, 5)

    var prod1 = 1
    for (x in arr) prod1 *= x
    println("for: произведение=$prod1")

    var prod2 = 1
    var i = 0
    while (i < arr.size) {
        prod2 *= arr[i]
        i++
    }
    println("while: произведение=$prod2")

    var prod3 = 1
    arr.forEach { prod3 *= it }
    println("forEach: произведение=$prod3")

    val prod4 = arr.reduce { acc, el -> acc * el }
    println("reduce: произведение=$prod4")

    println("min=${arr.min()}, max=${arr.max()}")
}
