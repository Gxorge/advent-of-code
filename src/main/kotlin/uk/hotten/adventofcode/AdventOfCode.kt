package uk.hotten.adventofcode

import uk.hotten.adventofcode.aoc24.Day06


fun main() {

    val time = System.currentTimeMillis()
    val day = Day06();
    println("Init took ${System.currentTimeMillis() - time}ms to run.")

    val timeP1 = System.currentTimeMillis()

    day.part1()
    println("Part 1 took ${System.currentTimeMillis() - timeP1}ms to run.")

    val timeP2 = System.currentTimeMillis()
    day.part2()
    println("Part 2 took ${System.currentTimeMillis() - timeP2}ms to run.")

    println("Both parts took ${System.currentTimeMillis() - time}ms to run.")
    
}