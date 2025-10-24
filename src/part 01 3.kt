fun greetings(name: String, age: Int) {
    println("Hello $name!")
    println("You are $age years old.")

    if (age >= 18) {
        println("eligible to apply for a driving license.")
    } else {
        println("not eligible to apply for a driving license.")
    }
}

fun main() {
    greetings("Kusal", 29)
    greetings("janith", 12)
}
