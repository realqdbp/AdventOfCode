package year2015

import input

object Day5 {
    val input = input()

    fun part1() = input
        .filterNot { it.contains(Regex("""ab|cd|pq|xy""")) }
        .filter { it.contains(Regex("""(\w)\1+""")) }
        .filter { it.contains(Regex("""^(?=(?:\w*[aeiou]){3})\w*$""")) }
        .size

    fun part2() = input
        .filter { it.contains(Regex("""(\w\w).*\1""")) }
        .filter { it.contains(Regex("""(\w).\1""")) }
        .size
}