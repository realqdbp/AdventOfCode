package year2015

import input
import kotlin.collections.forEach
import kotlin.math.max

object Day6 {
    val regex = Regex("""(turn on|turn off|toggle)\s(\d+,\d+)\s\w*\s(\d+,\d+)""")

    val input = input().map { inputLine ->
        regex.find(inputLine)!!.groupValues.let { (_, instruction, pointA, pointB) ->
            Pair(
                instruction,
                Pair(
                    pointA.split(",").let { Pair(it[0].toInt(), it[1].toInt()) },
                    pointB.split(",").let { Pair(it[0].toInt(), it[1].toInt()) }
                )
            )
        }
    }

    fun part1() = input
        .fold(Array(1000) { Array(1000) { false } } ) { lights, (instruction, points) ->
            (points.first.first..points.second.first).forEach { x ->
                (points.first.second..points.second.second).forEach { y ->
                    when (instruction) {
                        "toggle" -> lights[x][y] = !lights[x][y]
                        "turn on" -> lights[x][y] = true
                        "turn off" -> lights[x][y] = false
                    }
                }
            }
            lights
        }
        .sumOf { light -> light.count { it } }

    fun part2() = input
        .fold(Array(1000) { Array(1000) { 0 } } ) { lights, (instruction, points) ->
            (points.first.first..points.second.first).forEach { x ->
                (points.first.second..points.second.second).forEach { y ->
                    when (instruction) {
                        "toggle" -> lights[x][y] += 2
                        "turn on" -> lights[x][y] += 1
                        "turn off" -> lights[x][y] = max(lights[x][y] - 1, 0)
                    }
                }
            }
            lights
        }
        .sumOf { it.sum() }
}