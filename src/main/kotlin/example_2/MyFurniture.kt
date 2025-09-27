package example_2

open class MyFurniture(
    val material: String = "wood",
    val legs: Int = 4,
) {
    open fun printMe() {
        println("material: ${material}, legs: ${legs}")
    }
}

