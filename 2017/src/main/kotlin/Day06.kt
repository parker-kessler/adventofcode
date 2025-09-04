package advent.of.code

@Files("/Day06.txt")
class Day06 : Puzzle<IntArray, Int> {

    override fun parse(input: List<String>): IntArray = input.first().let { line ->
        line.split("\t").map { it.toInt() }
    }.toIntArray()

    override fun partOne(input: IntArray): Int {
        val set = mutableSetOf(input.joinToString())
        var iterations = 0
        while (true) {
            performCycle(input)
            iterations++
            if (!set.add(input.joinToString())) {
                return iterations
            }
        }
    }

    override fun partTwo(input: IntArray): Int {
        val map = mutableMapOf(input.joinToString() to 0)
        var iterations = 0
        while (true) {
            performCycle(input)
            iterations++
            val previous = map.getOrPut(input.joinToString()) { iterations }
            if (previous != iterations) return iterations - previous
        }
    }

    private fun performCycle(banks: IntArray) {
        var max = 0
        banks.forEachIndexed { index, i ->
            if (i > banks[max]) {
                max = index
            }
        }
        val amount = banks[max]
        banks[max] = 0
        repeat(amount) { index ->
            banks[(max + index + 1) % banks.size]++
        }
    }

}

fun main() {
    execute(Day06::class)
}
