package advent.of.code

@Files("/Day02.txt")
class Day02 : Puzzle<List<LongRange>, Long> {
    override fun parse(input: List<String>): List<LongRange> = input.first().split(",").map {
        it.substringBefore("-").toLong().. it.substringAfter("-").toLong()
    }

    override fun partOne(input: List<LongRange>): Long {
        return input.sumOf { findInvalids(it, repeatLimit = 2).sum() }
    }

    override fun partTwo(input: List<LongRange>): Long {
        return input.sumOf { findInvalids(it, repeatLimit = 15).sum() }
    }

    private fun findInvalids(range: LongRange, repeatLimit: Int) = mutableSetOf<Long>().apply {
        var current = 1
        do {
            val possibilities = (2..repeatLimit).map { limit ->
                try {
                    current.toString().repeat(limit).toLong()
                } catch (e: NumberFormatException) {
                    Long.MAX_VALUE
                }
            }
            possibilities.filter { it in range }.forEach { add(it) }
        } while (possibilities.any { it < range.last }.also { current++ })
    }

}

fun main() {
    execute(Day02::class)
}
