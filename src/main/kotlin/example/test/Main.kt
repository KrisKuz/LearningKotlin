package example.test

import example.classes.MyBaseClass
import example.classes.MyClass

object Main {
    @JvmStatic
    fun main(args: Array<String>) {
        println("///////////////////////// START")

        val myBaseClassObject = MyBaseClass()
        myBaseClassObject.printMe()





        val myBaseClassObject2 = MyBaseClass(
        )
        myBaseClassObject2.printMe()


        val myClassObject = MyClass(
            "main",
            "main",
            "main"
        )
        myClassObject.printMe()
    }
}