package practice

import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotSame
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.test.fail

class ColorTestingDemo { // testing individual functionalities / flows
    /**
     * Testing
     * - Unit testing - individual testing
     * - Integration testing - test a combination of components
     * - End to End - Full journey / system
     * - Performance testing
     * - Property based testing
     * etc
     */

    private val black = Color(0,0,0)
    private val red = Color(255,0,0)
    private val green = Color(0,255,0)
    private val blue = Color(0,0,255)
    private val yellow = Color(255,255,0)

    // initialize this before every test
    private lateinit var colors: List<Color> // lateinit - initialised later in the application

    @BeforeEach
    fun individualSetup() { // should run before every test
        println("individual setup")
        colors = listOf(red,green,blue,yellow)
    }

    @AfterEach
    fun individualCleanup() { // run after every test
        println("individual test cleanup")
        colors = listOf()
    }

    @Test
    fun testCombine() {
        println("Testing the + operator on colors")
        assertTrue { // the most general assertion
            red + green == yellow
        }

        // testing library has assertions, similar to other testing libraries
        // equality
        assertEquals(red + green, yellow, "Operator + should combine color channels")
        // sameness = testing the same instance (reference equality)
        // assertSame(red + green, yellow)
        // negative assertions: not same, not contains, ...
        assertNotSame(red + green, yellow)
        // assertContains: collection contains an element
        // assertThrows: test whether your code throws an expected exception

        // can fail the test
        if (red + green != yellow) {
            fail("The operator + doesn't work! Or maybe something else...")
        }
    }

    @Test
    fun simpleTest() {
        println("A test!!!!")
    }

    companion object {
        // Equivalent to java "static" functions i.e tied to the class not the instance
        @JvmStatic // <----- compiles to a static function in bytecode
        @BeforeAll
        fun suiteSetup() { // will run before any function in the suite
            println("Suite setting up")
        }

        @JvmStatic // <----- compiles to a static function in bytecode
        @AfterAll
        fun suiteCleanup() { // will run after any function in the suite
            println("happily ever after")
        }
    }

}