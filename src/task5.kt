fun main() {
    val arr = arrayOf(1, 5, 2, 6, 3, 7, 4)

    println("через for:")
    for (i in 1 until arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            println(arr[i])
        }
    }

    println("через while:")
    var i = 1
    while (i < arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            println(arr[i])
        }
        i++
    }

    println("через forEach:")
    arr.forEachIndexed { index, value ->
        if (index > 0 && index < arr.size - 1) {
            if (value > arr[index - 1] && value > arr[index + 1]) {
                println(value)
            }
        }
    }
}
