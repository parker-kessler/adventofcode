package advent.of.code

@Files("/Day03.txt")
class Day03 : Puzzle<List<String>, Long> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>) = input.sumOf { findLargestJoltage(it, 2) }

    override fun partTwo(input: List<String>) = input.sumOf { findLargestJoltage(it, 12) }

    private fun findLargestJoltage(bank: String, count: Int): Long {
        val largestBatteries = mutableListOf<Char>()
        var availableBatteries = bank.dropLast(count)
        repeat(count) { step ->
            availableBatteries += bank[bank.length - count + step]
            val maxIndex = availableBatteries.indices.maxBy { availableBatteries[it].code }
            largestBatteries.add(availableBatteries[maxIndex])
            availableBatteries = availableBatteries.drop(maxIndex + 1)
        }
        return largestBatteries.joinToString("").toLong()
    }
}

fun main() {
    execute(Day03::class)
}
