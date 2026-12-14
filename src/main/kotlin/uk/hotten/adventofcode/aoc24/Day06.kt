package uk.hotten.adventofcode.aoc24

import uk.hotten.adventofcode.AOCDay

class Day06: AOCDay(24, "day06.txt") {

    val obstructions = mutableMapOf<Pair<Int, Int>, Char>();

    var guard: Pair<Int, Int> = Pair(0,0);
    var xMax: Int = 0;
    var yMax: Int = 0;

    init {
        var y = 0;
        for (line in getInput()) {
            var x = 0;
            for (char in line) {
                if (char == '#')
                    obstructions[Pair(x, y)] = char;
                else if (char == '^')
                    guard = Pair(x, y);

                x++;
            }

            y++;
        }
        yMax = y;
        xMax = getInput()[0].length;
    }

    override fun part1() {
        val visited = mutableListOf<Pair<Int, Int>>();
        var guardX = guard.first;
        var guardY = guard.second;
        var direction = "up";

        while (guardX in 0 until xMax && guardY in 0 until yMax) {
            if (!visited.contains(Pair(guardX, guardY))) visited.add(Pair(guardX, guardY));
            when (direction) {
                "up" -> {
                    direction = check(Pair(guardX, guardY-1), "up");
                    if (direction == "up") guardY-=1;
                }

                "right" -> {
                    direction = check(Pair(guardX+1, guardY), "right");
                    if (direction == "right") guardX+=1;
                }

                "down" -> {
                    direction = check(Pair(guardX, guardY+1), "down");
                    if (direction == "down") guardY+=1;
                }

                "left" -> {
                    direction = check(Pair(guardX-1, guardY), "left");
                    if (direction == "left") guardX-=1;
                }
            }
        }

        println("Total visited ${visited.size}");
    }

    fun check(newLoc: Pair<Int, Int>, direction: String): String {
        if (obstructions[newLoc] != null) {
            if (direction == "up") return "right";
            else if (direction == "right") return "down";
            else if (direction == "down") return "left";
            else if (direction == "left") return "up";
        }

        return direction;
    }

    override fun part2() {
        //TODO("Not yet implemented")
    }

}