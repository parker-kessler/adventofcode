package advent.of.code

import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

@Files("/Test.txt")
class Day07 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val v = input.mapIndexed { index, line ->
            val parts = line.split("\t")

//            ISO_OFFSET_DATE_TIME
            println(parts[0])
            val translated = ZonedDateTime.parse(parts[0], DateTimeFormatter.ISO_OFFSET_DATE_TIME)
                .withFixedOffsetZone()
                .minusMinutes(parts[2].toLong())
                .plusMinutes(parts[1].toLong())
                .zone

            translated
        }


        println(v.joinToString("\n"))


        return 0
    }

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day07::class)
}
