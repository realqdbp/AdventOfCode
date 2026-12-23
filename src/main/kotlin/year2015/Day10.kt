package year2015

import input

object Day10 {
    val input = input()[0]

    fun part1() = (1..40).fold(input) { acc, _ -> lookAndSay(acc) }.length
    fun part2() = (1..50).fold(input) { acc, _ -> lookAndSay(acc) }.length

    private fun lookAndSay(string: String): String {
        return buildString {
            var index = 0
            while (index < string.length) {
                val char = string[index]
                var charCount = 1

                while (charCount + index < string.length && string[charCount + index] == char) ++charCount

                append(charCount).append(char)
                index += charCount
            }
        }
    }
}