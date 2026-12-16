import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.reflect.full.declaredMemberFunctions

fun main() {
    (2015..2026).forEach { year ->
        (1..25).forEach { day ->
            try {
                val dayObj = Class.forName("year$year.Day$day", false, object {}.javaClass.classLoader).kotlin.objectInstance ?: return@forEach

                printAll(
                    day, dayObj::class.declaredMemberFunctions
                    .filter { it.name.startsWith("part") }
                    .map { i -> i.call(dayObj) }
                )
            } catch (_: ClassNotFoundException) { return@forEach }
        }
    }
}

private fun printAll(day: Int, items: List<Any?>) = println(items.joinToString(", ", "Day $day: ") { it.toString() })

/**
 * Returns the Files content from `resources/packageName/ClassName.txt`
 * as a List of Strings, each String being a new Line.
 */
fun Any.input() = Path("src/main/resources/${javaClass.packageName}/${javaClass.simpleName}.txt")
    .readText()
    .trim()
    .lines()
    .map(String::trim)