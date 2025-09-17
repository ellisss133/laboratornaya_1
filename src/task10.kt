open class Vehicle(
    open val speed: Int = 0,
    open val name: String = "транспорт"
) {
    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat : Vehicle(20, "лодка") {
    override fun start() = println("лодка плывёт со скоростью $speed км/ч")
    override fun stop() = println("лодка остановилась на воде")
}

class Plane : Vehicle(600, "самолет") {
    override fun start() = println("самолет взлетел со скоростью $speed км/ч")
    override fun stop() = println("самолет приземлился")
}

class Tank : Vehicle(50, "танк") {
    override fun start() = println("танк поехал со скоростью $speed км/ч")
    override fun stop() = println("танк остановился")
}

fun main() {
    val vehicles = listOf(Boat(), Plane(), Tank())
    vehicles.forEach {
        it.start()
        it.stop()
    }
}
