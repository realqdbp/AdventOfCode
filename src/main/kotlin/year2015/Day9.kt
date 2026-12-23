package year2015

import input
import kotlin.collections.fold
import kotlin.collections.minus
import kotlin.streams.asStream

object Day9 {
    val regex = Regex("""(\w+)\sto\s(\w+)\s=\s(\d+)""")
    val input = input().map { inputLine ->
        regex.find(inputLine)!!.groupValues.let { Triple(it[1], it[2], it[3].toInt()) }
    }

    val locations = input.flatMap { listOf(it.first, it.second) }.toSet()
    val distances = input.flatMap {
        listOf("${it.first}, ${it.second}" to it.third, "${it.second}, ${it.first}" to it.third)
    }.toMap()

    fun part1(): Int {
        return locations.permutations().mapNotNull { permutation ->
            permutation.zipWithNext { origin, destination ->
                distances["$origin, $destination"] ?: return@mapNotNull null
            }
        }.minOf { it.sum() }
    }

    fun part2(): Int {
        return locations.permutations().mapNotNull { permutation ->
            permutation.zipWithNext { origin, destination ->
                distances["$origin, $destination"] ?: return@mapNotNull null
            }
        }.maxOf { it.sum() }
    }

    private fun Set<String>.permutations(builtSequence: List<String> = emptyList()): Set<List<String>> =
        if (this.isEmpty()) setOf(builtSequence)
        else this.flatMap { (this - it).permutations(builtSequence + it) }.toSet()
}