package advent.of.code

import kotlin.math.max

@Files("/Day05.txt")
class Day05 : Puzzle<Day05.ElfDatabase, Long> {

    data class ElfDatabase(val ranges: List<LongRange>, val ids: List<String>)

    override fun parse(input: List<String>): ElfDatabase {
        val (rawRanges, ids) = input.filter { it.isNotBlank() }.partition { '-' in it }
        val ranges = rawRanges.map { range -> range.split('-').map { it.toLong() }.let { it[0]..it[1] } }
        return ElfDatabase(ranges, ids)
    }

    override fun partOne(input: ElfDatabase): Long {
        return input.ids.map { it.toLong() }.count { id -> input.ranges.any { range -> range.contains(id) } }.toLong()
    }

    override fun partTwo(input: ElfDatabase): Long {
        val condensed = mutableListOf<LongRange>()
        input.ranges.sortedBy { it.first }.forEach { range ->
            if (condensed.isEmpty() || !range.overlaps(condensed.last())) {
                condensed.add(range)
            } else {
                val overlap = condensed.removeLast()
                condensed.add(overlap.first..max(range.last, overlap.last))
            }
        }
        return condensed.sumOf { it.last - it.first + 1 }
    }

    private fun LongRange.overlaps(other: LongRange) = last >= other.first && other.last >= first

}

fun main() {
    execute(Day05::class)
}
