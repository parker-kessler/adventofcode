package advent.of.code

import java.nio.charset.Charset
import java.nio.charset.StandardCharsets.UTF_8
import java.nio.charset.StandardCharsets.UTF_16LE
import java.nio.charset.StandardCharsets.UTF_16BE
import java.nio.charset.StandardCharsets.ISO_8859_1

@Files("/Day13.txt")
class Day13 : Puzzle<List<String>, Int> {

    private val encodings = listOf(UTF_8, UTF_16LE, UTF_16BE, ISO_8859_1)

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val words = input.takeWhile { it.isNotBlank() }
            .map { line ->
                val (encoding, startIndex) = when {
                    line.startsWith("efbbbf") -> UTF_8 to 6
                    line.startsWith("fffe") -> UTF_16LE to 4
                    line.startsWith("feff") -> UTF_16BE to 4
                    else -> encodings.first { line.convert(it).all { c -> c.isUpperCase() || c.isLowerCase() } } to 0
                }
                line.substring(startIndex).convert(encoding)
            }

        return input.takeLastWhile { it.isNotBlank() }.map { it.trim() }.sumOf { puzzle ->
            val letter = puzzle.indexOfFirst { it != '.' }

            for ((index, word) in words.withIndex()) {
                if (word.length == puzzle.length && puzzle[letter] == word[letter]) {
                    return@sumOf index + 1
                }
            }
            return@sumOf 0
        }
    }

    private fun String.convert(charset: Charset) = String(chunked(2).map { it.hexadecimalByte() }.toByteArray(), charset)

    private fun String.hexadecimalByte(): Byte = toInt(16).toByte()

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day13::class)
}
