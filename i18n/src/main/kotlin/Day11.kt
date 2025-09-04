package advent.of.code

import java.util.Locale

@Files("/Day11.txt")
class Day11 : Puzzle<List<String>, Int> {

    companion object {
        private const val UPPERCASE = "ΑΒΓΔΕΖΗΘΙΚΛΜΝΞΟΠΡΣΤΥΦΧΨΩ"
        private val Odysseus = listOf("Οδυσσευς", "Οδυσσεως", "Οδυσσει", "Οδυσσεα", "Οδυσσευ")
            .map { it.uppercase(Locale.getDefault()) }
    }

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val map = Odysseus.associateWith { 0 }.toMutableMap()

        var rotation = Odysseus
        repeat(UPPERCASE.length - 1) { turns ->
            rotation = rotation.map { it.rotate() }
            rotation.forEach { map[it] = UPPERCASE.length - turns - 1 }
        }

        return input.map { it.uppercase(Locale.getDefault()) }
            .sumOf { line -> map.entries.firstOrNull { line.contains(it.key) }?.value ?: 0 }
    }

    private fun String.rotate(): String = map {
        UPPERCASE[(UPPERCASE.indexOf(it) + 1) % UPPERCASE.length]
    }.joinToString("") { it.toString() }

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day11::class)
}
