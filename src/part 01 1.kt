fun whoAmI(value: Any) {
    println("The type is: " + value::class.simpleName)
}

fun main() {
    whoAmI(100)
    whoAmI(7.99)
    whoAmI("SLIIT")
    whoAmI(true)
}
