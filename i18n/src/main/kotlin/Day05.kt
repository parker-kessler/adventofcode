package advent.of.code

import java.text.BreakIterator

@Files("/Day05.txt")
class Day05 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val maxWidth = input.maxOf { mapIndexToString(it).size }
        var count = 0
        var y = 0
        input.forEach { line ->
            mapIndexToString(line)[y]?.takeIf { it == "\uD83D\uDCA9" }?.let { count++ }
            y = (y + 2) % maxWidth
        }
        return count
    }

    private fun mapIndexToString(line: String): Map<Int, String> {
        // Create BreakIterator for character boundaries
        val breakIterator = BreakIterator.getCharacterInstance()

        // Set the string for the BreakIterator to work on
        breakIterator.setText(line)

        val indices = mutableMapOf<Int, String>()
        var start = breakIterator.first()
        var index = 0

        // Iterate over the boundaries
        while (start != BreakIterator.DONE) {
            val end = breakIterator.next()
            if (end != BreakIterator.DONE) {
                indices[index++] = line.substring(start, end)
            }
            start = end
        }

        return indices
    }

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day05::class)
}
