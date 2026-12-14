package uk.hotten.adventofcode.aoc26

import uk.hotten.adventofcode.AOCDay

class Day02: AOCDay(26, "day02.txt") {

    val program: String = getInput()[0];

    val r = 0
    val o = 1
    val y = 2
    val g = 3
    val b = 4
    val v = 5

    // pattern is roygbv repeated
    override fun part1() {
        println("Steps: ${run(program)}")
    }

    override fun part2() {
        val count: HashMap<Char, Int> = HashMap()
        count['r'] = 0
        count['o'] = 0
        count['y'] = 0
        count['g'] = 0
        count['b'] = 0
        count['v'] = 0

        for (ins in program) {
            count[ins] = count[ins]!! + 1
        }

        val order = "vbgyo"

        val newProgram = buildString {
            repeat(count['r'] ?: 0) { append('r') }
            for (c in order) {
                repeat(count[c] ?: 0) { append(c) }
            }
        }

        println("New program: $newProgram")

        println("Steps: ${run(newProgram)}")

    }

    fun run(program: String): Int {
        var currentPoint = 0
        for (ins in program) {
            val currentlyOn = currentPoint.mod(6)

            var int = 0;
            if (ins == 'r') int = r
            else if (ins == 'o') int = o
            else if (ins == 'y') int = y
            else if (ins == 'g') int = g
            else if (ins == 'b') int = b
            else if (ins == 'v') int = v

            if (currentlyOn >= int) {
                currentPoint += (6 - currentlyOn) + int
            } else {
                currentPoint += int - currentlyOn
            }

        }

        return currentPoint;
    }
}