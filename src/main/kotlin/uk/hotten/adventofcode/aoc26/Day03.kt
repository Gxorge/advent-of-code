package uk.hotten.adventofcode.aoc26

import uk.hotten.adventofcode.AOCDay

class Day03: AOCDay(26, "day03.txt") {

    val grid: HashMap<Pair<Int, Int>, Boolean> = HashMap()
    init {
        for (x in getInput()[0].indices) {
            for (y in getInput().indices) {
                grid[Pair(x, y)] = getInput()[y][x] == '#'
            }
        }
    }

    override fun part1() {
        var totalSquares = 0

        for (y in getInput().indices) {
            for (x in getInput()[0].indices) {
                if (grid[Pair(x, y)] == true) {
                    totalSquares += searchForTrees(x, y)
                }
            }
        }

        println("Total squares: $totalSquares")
    }

    override fun part2() {

    }

    fun searchForTrees(startX: Int, startY: Int): Int {
        var complete = 0
        for (x in startX+1 until getInput()[0].length) {
            if (grid[Pair(x, startY)] == true) {
                val diff = x - startX

                if (grid[Pair(x, startY+diff)] == true // Checking for trees down from the right
                    && grid[Pair(startX, startY+diff)] == true) // Check for trees down from the left
                    complete++
            }
        }

        return complete
    }
}