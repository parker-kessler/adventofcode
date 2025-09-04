package advent.of.code

import java.time.Duration
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

@Files("/Day04.txt")
class Day04 : Puzzle<List<String>, Long> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Long {
        return input.chunked(3).sumOf {
            Duration.between(parse(it[0]), parse(it[1])).toMinutes()
        }
    }

    private fun parse(line: String): ZonedDateTime {
        val removePrefix = line.dropWhile { !it.isWhitespace() }.dropWhile { it.isWhitespace() }
        val timeZone = removePrefix.takeWhile { !it.isWhitespace() }
        val dateTime = removePrefix.dropWhile { !it.isWhitespace() }.dropWhile { it.isWhitespace() }

        return LocalDateTime.parse(dateTime, DateTimeFormatter.ofPattern("MMM dd, yyyy, HH:mm"))
            .atZone(ZoneId.of(timeZone))
    }

    override fun partTwo(input: List<String>): Long = 0
}

fun main() {
    execute(Day04::class)
}
