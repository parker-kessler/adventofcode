package advent.of.code

@Files("/Day03.txt")
class Day03 : Puzzle<Int, Int> {

    companion object {
        val DIRECTIONS = listOf(1 to 0, 0 to 1, -1 to 0, 0 to -1)
        val ADJACENT_DIRECTIONS = DIRECTIONS + listOf(1 to 1, 1 to -1, -1 to 1, -1 to -1)
    }

    override fun parse(input: List<String>) = input.first().toInt()

    override fun partOne(input: Int): Int {
        var step = 2

        val stepToAmount = (0..3).map { 0 to 1 }.toMutableList()
        while (stepToAmount.last().second < input) {
            stepToAmount.removeFirst().let { (a, b) -> stepToAmount.add(a + 1 to b + step) }.also { step += 2 }
        }

        val (lessStep, lessAmount) = stepToAmount[stepToAmount.size - 2]
        val (moreStep, moreAmount) = stepToAmount[stepToAmount.size - 1]
        val mid = (moreAmount - lessAmount) / 2 + lessAmount
        return if (input > mid) input - mid + moreStep else mid - input + lessStep
    }

    /**
     * override fun partOne(input: Int): Int {
     *     var current = 0 to 0
     *     val lengths = mutableListOf(1, 1)
     *     var index = 1
     *
     *     val directions = DIRECTIONS.toMutableList()
     *     while (true) {
     *         val direction = directions.removeFirst().also { directions.add(it) }
     *         val length = lengths.removeFirst().also { lengths.add(it + 1) }
     *         repeat(length) {
     *             current = current.first + direction.first to current.second + direction.second
     *             if (input == ++index) return abs(current.first) + abs(current.second)
     *         }
     *     }
     * }
     *
     */

    override fun partTwo(input: Int): Int {
        val amounts = mutableMapOf((0 to 0) to 1)
        val lengths = mutableListOf(1, 1)
        val directions = DIRECTIONS.toMutableList()

        var current = 0 to 0

        while (true) {
            val direction = directions.removeFirst().also { directions.add(it) }
            val length = lengths.removeFirst().also { lengths.add(it + 1) }
            repeat(length) {
                current = current.first + direction.first to current.second + direction.second
                val sum = ADJACENT_DIRECTIONS.mapNotNull { amounts[current.first + it.first to current.second + it.second] }.sum()
                if (sum > input) return sum else amounts[current] = sum
            }
        }
    }
}

fun main() {
    execute(Day03::class)
}
