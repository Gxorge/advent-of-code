package uk.hotten.adventofcode.aoc24

import uk.hotten.adventofcode.AOCDay

class Day05: AOCDay(24, "day05test.txt") {

    // parse rulesets
    val beforePages: MutableMap<Int, MutableList<Int>> = mutableMapOf();
    val lines: MutableList<String> = mutableListOf();

    init {
        var rules = true;
        for (line in getInput()) {
            if (line.isEmpty()) {
                rules = false;
                continue;
            }
            if (rules) {
                val split = line.split('|');
                if (beforePages[split[0].toInt()] == null) {
                    beforePages[split[0].toInt()] = mutableListOf();
                }
                beforePages[split[0].toInt()]!!.add(split[1].toInt());
            } else {
                lines.add(line);
            }
        }
    }

    override fun part1() {
        for (line in lines) {
            val split = mutableListOf<Int>();
            line.split(',').forEach { split.add(it.toInt()); }

            
        }
    }

    override fun part2() {
        TODO("Not yet implemented")
    }

}