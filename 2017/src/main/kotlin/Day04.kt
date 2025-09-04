package advent.of.code

@Files("/Day04.txt")
class Day04 : Puzzle<List<List<String>>, Int> {

    override fun parse(input: List<String>) = input.map { it.split(" ") }

    override fun partOne(input: List<List<String>>): Int {
        return input.count { it.size == it.toSet().size }
    }

    override fun partTwo(input: List<List<String>>): Int {
        return input.count { words -> words.size == words.map { word ->
            val letterCount = word.groupingBy { it }.eachCount()
            val sb = StringBuilder()
            ('a'..'z').forEach { c -> letterCount[c]?.let { sb.append(c).append(it) }}
            sb.toString()
        }.toSet().size }
    }
}

fun main() {
    execute(Day04::class)
}
