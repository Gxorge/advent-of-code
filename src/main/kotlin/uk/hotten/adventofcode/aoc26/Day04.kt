package uk.hotten.adventofcode.aoc26

import uk.hotten.adventofcode.AOCDay

class Day04: AOCDay(26, "day04.txt") {

    override fun part1() {
        println("Total: ${calculate(getInput())}")
    }

    override fun part2() {
        val newInput = buildString {
            for (line in getInput())
                append(line.trim())
        }

        val list = ArrayList<String>()
        list.add(newInput)

        println("Total: ${calculate(list)}")
    }

    fun calculate(input: List<String>): Int {
        var total = 0

        for (line in input) {
            for (k in 1..line.length) {
                var valid = true
                val notes: Array<Char?> = arrayOfNulls(k)

                for (i in line.indices) {
                    val mod = i.mod(k)

                    if (line[i] == '?') {
                        continue
                    }

                    if (notes[mod] == null) {
                        notes[mod] = (line[i])
                    } else {
                        if (notes[mod] != line[i]) {
                            valid = false
                        }
                    }
                }

                if (valid) {
                    total += k
                    break
                }
            }
        }

        return total
    }

}