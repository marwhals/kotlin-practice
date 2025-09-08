package functional_programming

object FunctionalCollections {

    fun concatenate(n: Int, s: String): String =
        if (n <= 0) ""
        else s + concatenate(n - 1, s)

    fun demoLists() {
        val numbers = listOf(1, 2, 3, 4, 5)
        // mapping
        val tenxNumbers = numbers.map { x -> x * 10 }
        // may return a different list type
        val kotlinRepeated = numbers.map { x -> concatenate(x, "Kotlin") }

        // filtering
        val evenNumbers = numbers.filter { x -> x % 2 == 0 }

        // doing something
        evenNumbers.forEach { x ->
            println(x)
        }

        // expand a list
        val expandedList = numbers.flatMap { x -> (1..x).toList() }
        println(expandedList)

        // reducing a list to a single value
        val numbersSum = numbers.fold(0) { a, b -> a + b }
        val numbersSum_v2 = numbers.reduce { a, b -> a + b }

        // processing with predicates
        val firstEven =
            numbers.find { x -> x % 2 == 0 } // returns nullable - the first item in the list passing the predicate
        val evenPrefix =
            numbers.takeWhile { x -> x % 2 == 0 } // returns a list containing the first items of the list, as long as the predicate holds true
        val evenCount = numbers.count { x -> x % 2 == 0 }

        // many more
        val stringRep = numbers.joinToString("|", "{", "}") { x -> x.toString() }
        println(stringRep)
    }

    fun demoSets() {
        val numbers = setOf(1, 2, 3, 4, 5)

        // check whether an entire set satisfies a predicate
        val lt10 = numbers.all { x -> x < 10 }
        val lt100 = numbers.none { x -> x >= 100 }
    }

    fun demoMaps() {
        val phonebook = mapOf(
            "Daniel" to 123,
            "Alice" to 999
        )

        // map, filter, flatMap... -- just for PAIRS not individual items

        // filtering keys
        val sectionA = phonebook.filterKeys { it.startsWith("A") } // map of all pairs whose keys start with A

        // mapping values
        val addSuffix =
            phonebook.mapValues { pair -> pair.value * 10 } // map of all pairs with the same keys, but values transformed

        // construct a map with a default value (avoid crashes for invalid keys)
        val phonebookWithDefault = phonebook.withDefault { invalidKey -> -9000 }
    }

    /**
     * Exercises
     * 1. you have a list of strings -> return a list of those strings' length
     *  ["kotlin", "is", "cool"] -> [6,2,4]
     * 2. you have two lists of numbers of the same size, return a sum of corresponding elements
     *  [1,2,3,4], [5,6,7,8] -> [6, 8, 10, 12]
     *   use the function .zip
     * 3. two lists of things, return all the combinations as strings, feel free to choose the format
     *  [1,2,3], ["black", "white", "red", "blue"] -> ["1-black", "1-white", "1-red", "1-blue", ...]
     * 4. list of strings, return the concatenation of all the strings
     *  ["kotlin", "is", "cool"] -> "kotliniscool"
     *  - reduce
     *  - fold
     * 5. concatenate "kotlin" a number of times, by using just the standard library API, NOT concatenate(n, s)
     */

    fun excercises() {
        // 1
        val strings = listOf("Something", "Something Else", "None of the somethings")
        val map = strings.map { strings -> strings.length }

        // 2
        val number_list = listOf(1, 2, 3)
        val number1: List<Int> = (1..20).toList()
        val number2: List<Int> = (1..20).map { int -> int * 2 }

        val sum = number1.zip(number2) { first, second -> first + second }
        val sum_v2 = number1.zip(number2).map { pair -> pair.first + pair.second }
        val sum_v3 = number1.zip(number2).map { it.first + it.second }

        // 3 - flatMap
        val numberFlatMap = number1
        val colors = listOf("red", "green", "blue", "cyan", "magenta", "yellow")
        val combinations = numberFlatMap.flatMap { number ->
            colors.map { color -> "--$number-$color--" }
        }

        // 4 - joinToString, reduce, fold
        val joinedString = strings.joinToString { "" }
        val joinedString2 = strings.joinToString()
        val joinedString3 = strings.reduce { a, b -> a + b }
        val joinedString4 = strings.fold("fold--->") { a, b -> a + b }

        // 5 kotlin concatenate 5 times
        val kotlinx5 = (1..5).joinToString { _ -> "kotlin" }
        val kotlinx5_v2 = (1..5)
            .toList()
            .map { x -> "kotlin" }
            .reduce { q, w -> q + w }


    }

    @JvmStatic
    fun main(args: Array<String>) {
    }
}