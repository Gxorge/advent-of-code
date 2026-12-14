package uk.hotten.adventofcode.aoc26

import uk.hotten.adventofcode.AOCDay
import kotlin.math.floor

class Day05: AOCDay(26, "day05.txt") {

    val buttons: List<String> = getInput()[0].split(" ").toList()

    override fun part1() {
        val seen = ArrayList<Int>()
        for (a in buttons) {
            for (b in buttons) {
                for (c in buttons) {
                    var num = 0
                    num = handleButton(num, a)!!
                    num = handleButton(num, b)!!
                    num = handleButton(num, c)!!
                    if (!seen.contains(num)) {
                        seen.add(num)
                        println("$num: $a $b $c")
                    }
                }
            }
        }


        println("Total: ${seen.sum()}")
    }

    override fun part2() {
        val reached = mutableSetOf(0)
        var current = setOf(0)

        while (current.isNotEmpty()) {
            val next = mutableSetOf<Int>()

            for (n in current) {
                for (button in buttons) {
                    val result = handleButton(n, button) ?: continue   // null = too big / does nothing
                    if (result !in reached) {
                        reached.add(result)
                        next.add(result)
                    }
                }
            }

            current = next
        }

        println(reached.sum())
    }

    fun handleButton(num: Int, button: String): Int? {
        if (button.contains('*'))
            return checkAndReturn(num * button[2].digitToInt())
        else if (button.contains('/')) {
            if (num == 0) return 0
            return checkAndReturn(floor(num / button[2].digitToInt().toDouble()).toInt())
        } else if (button.contains('>')) {
            val a = button[1]
            val b = button[4]
            var string = num.toString()
            string = string.replace(a, b)
            return checkAndReturn(string.toInt())
        } else if (button.contains('o')) {
            return checkAndReturn(convertToOctal(num))
        } else if (button.contains('b')) {
            var string = num.toString()
            if (string.length == 1)
                return 0

            string = string.subSequence(0, string.length - 1).toString()
            return checkAndReturn(string.toInt())
        } else {
            var string = num.toString()
            if (string[0] == '0')
                return checkAndReturn(button[1].digitToInt())
            string += button[1].digitToInt()
            return checkAndReturn(string.toInt())
        }
    }

    fun checkAndReturn(num: Int): Int? {
        if (num >= 10000) return null
        return num
    }

    fun convertToOctal(int: Int): Int {
        var decimal = int
        var octal = 0
        var i = 1

        while (decimal > 0) {
            val r = decimal % 8
            octal += r * i
            decimal /= 8
            i *= 10
        }

        return octal
    }
}