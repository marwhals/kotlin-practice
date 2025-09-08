package docker.practice.basics

// Unit == "void" in other languages
fun simpleFunction(arg: String): Unit {
    println("Just passed an argument: $arg") // string "template" or "interpolation"
    // 1000 lines of code
}

fun printHello() {
    println("I'm a simple no-arg function")
}

// concatenates aString count times
// concatenateString("Kotlin", 3) = "KotlinKotlinKotlin"
fun concatenateString(aString: String, count: Int): String {
    var result = ""
    for (i in 1..count) result += aString
    return result
}

// special syntax for single-expr functions
fun combineStrings(strA: String, strB: String): String = "$strA---$strB"

// recursion (functional programming)
fun concatenateStringRec(aString: String, count: Int): String = if (count <= 0) ""
else aString + concatenateStringRec(aString, count - 1)

// default args
fun demoDefaultArg(regularArg: String = "Kotlin", intArg: Int = 0) = "$regularArg------$intArg"

// nested function calls
fun complexFunction(someArg: String) {
    // very complex code
    fun innerFunction(innerArg: Int) {
        println("Outer arg: $someArg, inner arg: $innerArg")
    }
    // can use nested functions just inside here
    innerFunction(45)
}

/**
 * Exercises:
 * - Greeting function: (name, age) => "string"
 * - Factorial function n => 1 * 2 ...... * n
 * - Fibonacci : 1 2 3 5 8 ...... (n - 2) + (n - 1) = n
 * - Prime number test ...... prime(n) = true if prime , false if not
 *
 * Do recursive solutions as well
 */

fun greeting(name: String, age: Int): String = "Hi, I am $name and I am $age years old"

fun factorial(n: Int): Int {
    if (n <= 0) return 0

    var result = 1
    for (i in 1..n)
        result *= i
    return result
}

fun factorialRecursive(n: Int): Int =
    if (n <= 0) 0
    else if (n == 1) 1
    else n * factorialRecursive(n - 1)

fun fibonacciCalc(n: Int): Int =
    if (n <= 0) 0
    else if (n == 1) 1
    else if (n == 2) 2
    else fibonacciCalc(n - 1) + fibonacciCalc(n - 2)

fun fibonacciIterative(n: Int): Int {
    var smaller = 1
    var larger = 2

    if (n <= 0) return 0
    if (n == 1) return 1
    if (n == 2) return 2

    // 1 2 3 5 8 13 21
    //
    for (i in 3..n) {
        val next = smaller + larger
        smaller = larger
        larger = next
    }

    return larger
}

fun primeTester(n: Int): Boolean {
    for (divisor in 2..n / 2) // could square root
        if (n % divisor == 0)
            return false
    return true
}

//fun testPrimeRecursive(n: Int, d: Int = 2): Boolean =
tailrec fun testPrimeRecursive(n: Int, d: Int = 2): Boolean = // tailrec keyword to make sure the function is tail recursive
    if (n % d == 0) false
    else if (d > n / 2) true
    else testPrimeRecursive(n, d + 1) // <--- recursive tail cal ---> tail recursive. Very fast and JVM compiles this to loops in byte code.

fun main() {
//    simpleFunction("Kotlin")
//    simpleFunction("Scala")
//    println(concatenateString("Kotlin", 3))
//    println(concatenateString("Kotlin", 10))
//    println(concatenateStringRec("Kotlin", 3))
//    println(concatenateStringRec("Kotlin", 10))
    // default args demo
    val normalCall = demoDefaultArg("Kotlin", 32)
    val defaultCall = demoDefaultArg("Kotlin") // number 0 is passed automatically
    val multipleDefaultCall = demoDefaultArg() // both args are default
    val secondNormalCall = demoDefaultArg(intArg = 99) // name an argument
    val kotlinx3 = concatenateString(aString = "Kotlin", count = 3)

//    println(greeting("bob", 123))
    for (i in 0..10)
        println(fibonacciCalc(i))

}