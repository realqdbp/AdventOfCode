package year2015

import input

object Day2 {
    val input = input().map { it.split("x").map(String::toInt) }

    fun part1() = input
        .map { listOf(it[0] * it[1], it[1] * it[2], it[0] * it[2]) }
        .sumOf { it.sum() * 2 + it.min() }

    fun part2() = input
        .map { it.sorted() }
        .sumOf { ((it[0] + it[1]) * 2) + (it[0] * it[1] * it[2]) }
}