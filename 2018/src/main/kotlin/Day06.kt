package advent.of.code

@Files("/Day06.txt")
class Day06 : Puzzle<List<Pair<Int, Int>>, Int> {

    override fun parse(input: List<String>): List<Pair<Int, Int>> = input.map {
        val parts = it.split(", ")
        parts[0].toInt() to parts[1].toInt()
    }

    override fun partOne(input: List<Pair<Int, Int>>): Int {
        val moved = compact(input)

        val maxX = moved.maxOf { it.first }
        val maxY = moved.maxOf { it.second }

        println("maxX = $maxX, maxY = $maxY")

        return 0
    }

    private fun compact(input: List<Pair<Int, Int>>): List<Pair<Int, Int>> {
        val minX = input.minOf { it.first }
        val minY = input.minOf { it.second }

        return input.map { it.first - minX to it.second - minY }
    }

    override fun partTwo(input: List<Pair<Int, Int>>): Int {
        return 0
    }

}

fun main() {
    execute(Day06::class)
}
