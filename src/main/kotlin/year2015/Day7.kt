package year2015

object Day7 {
    fun d7() {
        data class Operations(
            val providerA: String,
            val providerB: String?,
            val operator: String?,
            val receiver: String,
        )
        val operators = Regex("""(AND|OR|NOT|LSHIFT|RSHIFT)""")

        val input = listOf("num -> x", "a AND b -> c")
            .map {
                val instructions = it.split("->")
                operators.find(instructions[0])?.groups[1]?.value.let { operator ->
                    // NOT LOGIC not implemented
                    if (operator == null) {
                        Operations(instructions[0], null, null, instructions[1])
                    } else {
                        val inputs = instructions[0].split(operator)
                        Operations(inputs[0], inputs[1], operator, instructions[1])
                    }
                }
            }
            .fold(mutableMapOf<String, Int>()) { acc, (providerA, providerB, operator, receiver) ->
                if (operator == null) {
                    acc[receiver] = providerA.intOrValue(acc)
                    acc
                } else {
                    when (operator) {
                        "AND" -> acc[receiver] = providerA.intOrValue(acc) and providerB!!.intOrValue(acc)
                        "OR" -> acc[receiver] = providerA.intOrValue(acc) or providerB!!.intOrValue(acc)
                        "NOT" -> acc[receiver] = providerA.intOrValue(acc).inv()
                        "LSHIFT" -> acc[receiver] = providerA.intOrValue(acc) shl providerB!!.toInt()
                        "RSHIFT" -> acc[receiver] = providerA.intOrValue(acc) shr providerB!!.toInt()
                    }
                    acc
                }
            }["a"]

        println(input ?: 0)
    }

    fun String.intOrValue(map: Map<String, Int>) = this.toIntOrNull() ?: map.getOrDefault(this, 0)
}