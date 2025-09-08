package object_orientated_programming

object Inheritance {
    open class Animal { // class can be inherited
        open fun eat() { // can be overridden in child classes
            println("I'm eating, naf, naf")
        }
    }

    class Dog : Animal() {
        override fun eat() {
            // super.eat() // calls the eat() method in the parent class
            println("I'm a dog, I chew things!")
        }
    }

    val lassie = Dog()
    val anAnimal: Animal = Dog() // subtype polymorphism

    // restrictions
    // need to provide a constructor for the parent class
    open class Person(open val name: String, open val age: Int)
    class Adult(override val name: String, override val age: Int, idCard: String) : Person(name, age)

    // restrict inheritance with the `final` keyword
    open class Travel(val destination: String) {
        final fun confirm(): String = "Congrats! You're going to $destination" // restricts overriding
        // final = cannot be overridden
    }

    open class Leisure {
        open fun confirmExperience(): String = "Chill"
    }

    open class Travel_V2(val destination: String) : Leisure() {
        // overriding stops here
        final override fun confirmExperience(): String = "Congrats! You're going to $destination"
    }

    class SpecialTickets : Travel_V2("USA") {
//        override fun confirmExperience(): String =
//            "Seeing Breaking Benjamin"
        // overriding stopped at Travel_V2
    }

    // sealing a type hierarchy = restricts inheritance to this file only
    sealed class ProtocolMessage(contents: String) // automatically open
    class BeginningExchange(flag: String, contents: String) : ProtocolMessage(contents)
    class Exchange(sender: String, receiver: String, contents: String) : ProtocolMessage(contents)
    object EndExchange : ProtocolMessage("")
    // no other subtypes of ProtocolMessage may exist outside this file

    // val nothing: Nothing = throw RuntimeException("Nothing")

    @JvmStatic
    fun main(args: Array<String>) {
        lassie.eat()
        anAnimal.eat()
    }
}