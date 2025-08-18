package docker.practice.oopfun

/**
 * Extensions
 * - We can add new methods to existing types even after they've been defined
 * ---> Reason - to make APIs and code nicer
 *
 * Fun Fact!!!!!
 * - Kotlin standard library is built on top of the Java standard library but with nicer extension methods
 *
 * Power Reason for extenion methods!!!!
 * - To grant new methods to certain types under "Certain Conditions"
 *
 * NOTE: Take care
 * - Extension methods may be shadowed by existing public methods with the same signature
 * - Extention methods may only use public properties/methods in their implementation
 *
 * See: Extension properties
 *
 */

object Extensions {

    // we can add Nnew methods & properties to existing types
    // 3.multiply("Kotlin")
    fun Int.multiply(aString: String): String {
        //  ^^^^^^^^^^^^ extension method
        var result = ""
        for (i in 1..this)
            result += aString
        return result
    }

    // extension properties
    val Int.nDigits: Int // extension property ---> cannot have a backing field ---> they require getters and setters
        get() {
            var result = 0
            var theNumber = this
            while (theNumber != 0) {
                theNumber /= 10
                result ++
            }
            return result
        }

    // restriction: can be shadowed (have the same signature) as a real method from the class
    // in this case the real method is called
    class Person(val name: String) {
        fun greet() = "Hi everyone, I'm $name."
    }

    fun Person.greet() =
        //  ^^^^^^ the "receiver" type
        "$name says: I HATE EVERYONE! AAAAARH!"

    /*
        compiler makes new synthetic function (hidden)
        fun greet($this: Person): String = ...
     */

    // restriction: in the impl of extension method, you can only access public properties/methods of `this`

    @JvmStatic
    fun main(args: Array<String>) {
        val kotlinx3 = 3.multiply("Kotlin")
        println(kotlinx3)
        println(123456.nDigits)

        val obiwan = Person("Obi-Wan Kenobi")
        println(obiwan.greet())
    }
}