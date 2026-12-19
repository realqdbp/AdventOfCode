package year2015

import input

object Day8 {
    val input = input()

    fun part1() = input.sumOf { it.length - it.trim('"').replace(Regex("""\\"|\\x.{2}|\\\\""")) { "." }.length }

    fun part2() = input.sumOf { Regex("""["\\]""").replace(it) { ".." }.length + 2 - it.length }
}