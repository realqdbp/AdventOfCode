package year2015

import input

object Day3 {
    val input = input()[0]

    fun part1(): Int {
        val houses = mutableSetOf(0 to 0)
        input.fold(0 to 0) { acc, char ->
            when (char) {
                '^' -> acc.first + 1 to acc.second
                '>' -> acc.first to acc.second + 1
                'v' -> acc.first - 1 to acc.second
                '<' -> acc.first to acc.second - 1
                else -> acc
            }.also { houses.add(it) }
        }
        return houses.size
    }

    fun part2(): Int {
        val houses = mutableSetOf(0 to 0)
        input.withIndex().groupingBy { it.index % 2 == 0 }
            .fold(0 to 0) { acc, (_, char) ->
                when (char) {
                    '^' -> acc.first + 1 to acc.second
                    '>' -> acc.first to acc.second + 1
                    'v' -> acc.first - 1 to acc.second
                    '<' -> acc.first to acc.second - 1
                    else -> acc
                }.also { houses.add(it) }
            }
        return houses.size
    }
}