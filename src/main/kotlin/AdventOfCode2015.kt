import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.reflect.full.declaredMemberFunctions

fun main() {
    (1..25).mapNotNull { day ->
        try {
            val dayObj = Class.forName("year2015.Day$day", false, object{}.javaClass.classLoader).kotlin.objectInstance ?: return@mapNotNull null

            printAll(day, dayObj::class.declaredMemberFunctions
                .filter { it.name.startsWith("part") }
                .map { i -> i.call(dayObj) }
            )
        } catch (_: ClassNotFoundException) { return@mapNotNull null }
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