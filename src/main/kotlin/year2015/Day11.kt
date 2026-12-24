package year2015

import input

object Day11 {
    val input = input()[0]

    // THIS COULD DEFINITELY BE OPTIMIZED, but it's Christmas today, so... NOT TODAY

    fun part1(): String {
        var password = input
        while (!password.isValidPassword()) password = password.increment()
        return password
    }

    fun part2(): String {
        var password = part1().increment()
        while (!password.isValidPassword()) password = password.increment()
        return password
    }

    private fun String.isValidPassword(): Boolean {
        return this.length == 8
                && this.none { it in "iol" }
                && Regex("""(\w)\1""").findAll(this).map { it.groupValues[0] }.toSet().size >= 2
                && this.windowed(3, 1) { it[0].code == it[1].code - 1 && it[0].code == it[2].code - 2 }.any { it }
    }

    private fun String.increment(): String {
        val reversed = this.reversed()
        val untilZ = reversed.indexOfFirst { it != 'z' }

        return "${"a".repeat(untilZ)}${(reversed[untilZ].code + 1).toChar()}${reversed.drop(untilZ + 1)}".reversed()
    }
}