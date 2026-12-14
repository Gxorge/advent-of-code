package uk.hotten.adventofcode.aoc24

import uk.hotten.adventofcode.AOCDay
import java.math.BigInteger

class Day07: AOCDay(24, "day07.txt") {

    override fun part1() {
        var total = "0".toBigInteger();

        for (line in getInput()) {
            val split = line.split(": ");
            val toReach = split[0].toBigInteger();

            val numSplit = split[1].split(" ");
            val nums = mutableListOf<BigInteger>()
            numSplit.forEach { n -> nums.add(n.toBigInteger()) }

            if (match(toReach, nums))
                total += toReach;
        }

        println("Total is $total");
    }

    fun match(toReach: BigInteger, nums: List<BigInteger>): Boolean {
        if (nums.size == 1)
            return toReach == nums[0];

        if (toReach % nums[nums.size-1] == "0".toBigInteger() && match(toReach / nums[nums.size-1], nums.dropLast(1)))
            return true;

        if (toReach > nums[nums.size-1] && match(toReach - nums[nums.size-1], nums.dropLast(1)))
            return true;

        return false;
    }

    override fun part2() {
        var total = "0".toBigInteger();

        for (line in getInput()) {
            val split = line.split(": ");
            val toReach = split[0].toBigInteger();

            val numSplit = split[1].split(" ");
            val nums = mutableListOf<BigInteger>()
            numSplit.forEach { n -> nums.add(n.toBigInteger()) }

            if (matchP2(toReach, nums))
                total += toReach;
        }

        println("Total is $total");
    }

    fun matchP2(toReach: BigInteger, nums: List<BigInteger>): Boolean {
        if (nums.size == 1)
            return toReach == nums[0];

        if (toReach % nums[nums.size-1] == "0".toBigInteger() && matchP2(toReach / nums[nums.size-1], nums.dropLast(1)))
            return true;

        if (toReach > nums[nums.size-1] && matchP2(toReach - nums[nums.size-1], nums.dropLast(1)))
            return true;

        if (toReach.toString().length > nums[nums.size-1].toString().length && toReach.toString().endsWith(nums[nums.size-1].toString())
            && matchP2((toReach.toString().dropLast(nums[nums.size-1].toString().length)).toBigInteger(), nums.dropLast(1)))
            return true;

        return false;
    }

}