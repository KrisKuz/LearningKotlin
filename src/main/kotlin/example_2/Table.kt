package example_2

class Table(
    material: String = "wood",
    legs: Int = 4,
    val shape: Shapes = Shapes.rectangle
) : MyFurniture(
    material = material,
    legs = legs,
) {
    override fun printMe() {
        println("Im ${shape} Table wth material: ${material}, legs: ${legs}")
    }
}
