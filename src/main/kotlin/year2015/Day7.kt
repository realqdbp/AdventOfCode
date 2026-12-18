package year2015

import input

object Day7 {
    data class Operations(
        val providerA: String,
        val providerB: String,
        val operator: String,
        val receiver: String,
    )

    val regex = Regex("""([a-z0-9]*)\s*([A-Z]*)\s*(\S*)\s*->\s*(\S*)""")

    val input = input().map { inputLine ->
        regex.find(inputLine)!!.groupValues.let { (_, providerA, operator, providerB, receiver) ->
            Operations(providerA, providerB, operator, receiver)
        }
    }

    fun part1() = calculateWires(input)["a"]

    fun part2() = calculateWires(input).let {
        calculateWires(input.toMutableList().apply {
            addFirst(Operations("${it["a"]}", "", "", "b"))
        })
    }["a"]

    fun calculateWires(operations: List<Operations>): Map<String, UShort?> {
        val wires = mutableMapOf<String, UShort?>()
        while (wires.isEmpty() || wires.values.contains(null)) {
            operations.forEach { (providerA, providerB, operator, receiver) ->
                if (wires[receiver] != null) return@forEach

                val valueA = providerA.value(wires)
                val valueB = providerB.value(wires)

                if (operator.isBlank()) wires[receiver] = valueA
                else when (operator) {
                    "AND" if valueA != null && valueB != null -> wires[receiver] = valueA and valueB
                    "OR" if valueA != null && valueB != null -> wires[receiver] = valueA or valueB
                    "NOT" if valueB != null -> wires[receiver] = valueB.inv()
                    "LSHIFT" if valueA != null -> wires[receiver] = ((valueA.toULong()) shl (valueB!!.toInt())).toUShort()
                    "RSHIFT" if valueA != null -> wires[receiver] = ((valueA.toULong()) shr (valueB!!.toInt())).toUShort()
                }
            }
        }
        return wires
    }

    fun String.value(map: Map<String, UShort?>) = this.toUShortOrNull() ?: map[this]
}