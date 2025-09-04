package advent.of.code

import java.nio.charset.StandardCharsets

@Files("/Day06.txt")
class Day06 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val words = input.takeWhile { it.isNotBlank() }
            .mapIndexed { index, word -> if ((index + 1) % 3 == 0) word.convert() else word }
            .mapIndexed { index, word -> if ((index + 1) % 5 == 0) word.convert() else word }
        val puzzles = input.takeLastWhile { it.isNotBlank() }.map { it.trim() }

        return puzzles.sumOf { puzzle ->
            val letter = puzzle.indexOfFirst { it != '.' }

            for ((index, word) in words.withIndex()) {
                if (word.length == puzzle.length && puzzle[letter] == word[letter]) {
                    return@sumOf index + 1
                }
            }
            return@sumOf 0
        }
    }

    private fun String.convert(): String = String(toByteArray(Charsets.ISO_8859_1), StandardCharsets.UTF_8)

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day06::class)
}
