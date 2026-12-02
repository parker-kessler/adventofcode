package advent.of.code

@Files("/Day04.txt")
class Day04 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>) = input

    override fun partOne(input: List<String>): Int {
        val guardTimes = mutableMapOf<Int, Int>()
        val guardRange = mutableMapOf<Int, MutableList<IntRange>>()

        var currentGuard = 0
        var start = 0
        input.sortedBy { it.take(19) }.forEach { line ->
            when {
                "shift" in line -> currentGuard = findGuard(line)
                "asleep" in line -> start = findTime(line)
                "wakes" in line -> {
                    val end = findTime(line) - 1

                    guardTimes.compute(currentGuard) { _, v -> (v ?: 0) + (end - start) }
                    guardRange.computeIfAbsent(currentGuard) { mutableListOf() }.add(start..end)
                }
            }
        }

        val maxGuard = guardTimes.maxBy { it.value }.key
        val maxTime = (0..59).maxBy { minute ->
            guardRange[maxGuard]?.count { it.contains(minute) } ?: 0
        }
        return maxGuard * maxTime
    }

    override fun partTwo(input: List<String>): Int {
        val guardRange = mutableMapOf<Int, MutableList<IntRange>>()

        var currentGuard = 0
        var start = 0
        input.sortedBy { it.take(19) }.forEach { line ->
            when {
                "shift" in line -> currentGuard = findGuard(line)
                "asleep" in line -> start = findTime(line)
                "wakes" in line -> {
                    val end = findTime(line) - 1

                    guardRange.computeIfAbsent(currentGuard) { mutableListOf() }.add(start..end)
                }
            }
        }

        var maxCount = 0
        var calculation = 0

        (0..59).forEach { minute ->
            guardRange.forEach {
                (guard, ranges) ->
                val count = ranges.count { range -> range.contains(minute) }
                if (count > maxCount) {
                    maxCount = count
                    calculation = minute * guard
                }
            }
        }

        return calculation
    }

    private fun findGuard(line: String): Int = "#[0-9]*".toRegex().find(line)?.value?.drop(1)?.toInt() ?: 0

    private fun findTime(line: String): Int = ":[0-9]*".toRegex().find(line)?.value?.drop(1)?.toInt() ?: 0


}

fun main() {
    execute(Day04::class)
}
