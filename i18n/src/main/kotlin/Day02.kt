package advent.of.code

import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

@Files("/Day02.txt")
class Day02 : Puzzle<List<String>, String> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): String {

        return input.map {
            ZonedDateTime.parse(it, DateTimeFormatter.ISO_OFFSET_DATE_TIME)
                .withZoneSameInstant(ZoneOffset.UTC)
                .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        }.groupingBy { it }.eachCount().filterValues { it == 4 }.keys.first().replace("Z", "+00:00")
    }

    override fun partTwo(input: List<String>): String = ""
}

fun main() {
    execute(Day02::class)
}
