package example.classes

open class MyBaseClass(
    val mainModule: String = "intellij.clouds.docker.integrationTests",
    val buildName:  String = "Fast Trusted Tests on Linux x86_64",
    val groupName: String = "DEV_CONTAINERS_FAST_INTEGRATION_TRUSTED_GROUP"
)  {
    fun printMe() {
        println("main module: ${mainModule}")
        println("buildName: ${buildName}")
        println("groupName: ${groupName}")
    }
}