package example_2

object TestMain {
    @JvmStatic
    fun main(args: Array<String>) {
        val myChair : Chair = Chair("metal")
//        myChair.printMe()

        val myTable : Table = Table(legs = 3,shape = Shapes.circle, material = "glass")
//        myTable.printMe()


        val myFurnitureList = listOf<MyFurniture>(myChair, myTable)
//        myFurnitureList.forEach {
//            it.printMe()
//        }
        for (furniture in myFurnitureList) {
            furniture.printMe()
        }
    }
}