package advent.of.code

@Files("/Day05.txt")
class Day05 : Puzzle<IntArray, Int> {

    override fun parse(input: List<String>): IntArray = input.map { it.toInt() }.toIntArray()

    override fun partOne(input: IntArray): Int {
        var index = 0
        var steps = 0
        while (index < input.size) {
            val jump = input[index]
            input[index]++
            index += jump
            steps++
        }

        return steps
    }

    override fun partTwo(input: IntArray): Int {
        var index = 0
        var steps = 0
        while (index < input.size) {
            val jump = input[index]
            input[index] += if (jump > 2) -1 else 1
            index += jump
            steps++
        }

        return steps
    }
}

fun main() {
    execute(Day05::class)
}
