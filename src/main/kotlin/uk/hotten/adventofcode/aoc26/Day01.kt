package uk.hotten.adventofcode.aoc26

import uk.hotten.adventofcode.AOCDay

class Day01: AOCDay(26, "day01.txt") {

    val map: HashMap<Int, Int> = HashMap()

    init {
        for (line in getInput()) {
            val num = line.toInt()
            if (map.containsKey(num)) {
                map[num] = map[num]!! + 1;
            } else {
                map[num] = 1;
            }
        }
    }

    override fun part1() {

        val top3Keys = map.entries.sortedByDescending { it.value }.take(3).map { it.key }

        val total = top3Keys[0] * top3Keys[1] * top3Keys[2]
        println("Ans: $total")
    }

    override fun part2() {
        val bottom3Keys = map.entries.sortedBy { it.value }.take(3).map { it.key }

        val total = bottom3Keys[0] * bottom3Keys[1] * bottom3Keys[2]
        println("Ans: $total")
    }

}