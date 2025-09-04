package advent.of.code

import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Files("/Day09.txt")
class Day09 : Puzzle<List<String>, String> {

    private val patterns = listOf("dd-MM-yy", "MM-dd-yy", "yy-dd-MM", "yy-MM-dd")

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): String {
        val personToDates = mutableMapOf<String, MutableList<String>>()
        input.forEach {
            val date = getDate(it)
            getPeople(it).forEach { person ->
                personToDates.getOrPut(person) { mutableListOf() }.add(date)
            }
        }

        val personToPattern = personToDates.map { (person, dates) ->
            person to patterns.first { pattern -> dates.all { date -> parseable(date, pattern) } }
        }.toMap()

        val tragedy = LocalDate.of(2001, 9, 11)

        return personToDates.filter { (person, dates) ->
            val pattern = personToPattern[person] ?: return@filter false
            dates.any { tragedy == LocalDate.parse(it, DateTimeFormatter.ofPattern(pattern)) }
        }.map { it.key }.sorted().joinToString(" ")
    }

    private fun parseable(date: String, pattern: String): Boolean {
        return try {
            val formatter = DateTimeFormatter.ofPattern(pattern)
            val parsedDate = LocalDate.parse(date, formatter)
            val correct = if (parsedDate.year > 2020) {
                LocalDate.of(parsedDate.year - 100, parsedDate.month, parsedDate.dayOfMonth)
            } else parsedDate
            correct.format(formatter) == date
        } catch (e: Exception) {
            false
        }
    }

    private fun getDate(line: String): String = line.substringBefore(':')

    private fun getPeople(line: String): Set<String> = line.substringAfter(':').split(',').map(String::trim).toSet()

    override fun partTwo(input: List<String>): String = ""
}

fun main() {
    execute(Day09::class)
}
