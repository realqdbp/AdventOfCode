package year2015

import input

object Day1 {
    val input = input()[0]

    fun part1() = input.partition { it == '(' }.let { it.first.length - it.second.length }

    fun part2(): Int = input.foldIndexed(1) { index, acc, char ->
        val newAcc = if (char == '(') acc + 1 else acc - 1
        if (newAcc == -1) return index
        newAcc
    }
}