package functional_programming

object HOFs {

    /**
     *  higher-order functions i.e: function that takes other functions as args/returns other functions as results
     */
    val aHof: (Int, (Int) -> Int) -> Int = { x, func -> x + func(1) }
    val anotherHof: (Int) -> ((Int) -> Int) = { x -> { y -> y + 2 * x } }

    val four = aHof(2) { arg -> arg + 1 }
    val four_v2 = anotherHof(1)(2)
    //            ^^^^^^^^^^^^^^^^ currying

    // curried functions
    val superAdder: (Int) -> (Int) -> Int = { x -> { y -> x + y } }
    val add3: (Int) -> Int = superAdder(3)
    val seven = add3(4)

    /**
        TODO Exercises
        1. conversion methods from curried and uncurried functions
        2. compose function values
     */

    @JvmStatic
    fun main(args: Array<String>) {

    }
}