import kotlin.math.sqrt

class Vector(val x: Double, val y: Double, val z: Double) {
    fun length() = sqrt(x * x + y * y + z * z)

    infix fun scalar(other: Vector) = x * other.x + y * other.y + z * other.z

    operator fun times(other: Vector) = this scalar other
}

fun dotProduct(v1: Vector, v2: Vector) = v1 scalar v2

fun main() {
    val v1 = Vector(1.0, 2.0, 3.0)
    val v2 = Vector(3.0, 2.0, 1.0)
    println("длина v1 = ${v1.length()}")
    println("скалярное произведение = ${v1 scalar v2}") // infix
    println("через оператор * = ${v1 * v2}")
    println("вне класса = ${dotProduct(v1, v2)}")
}
