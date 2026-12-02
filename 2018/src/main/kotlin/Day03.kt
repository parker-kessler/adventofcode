package advent.of.code

data class Fabric(
    val claim: Int,
    val x: Int,
    val y: Int,
    val width: Int,
    val height: Int,
) {
    fun contains(i: Int, j: Int): Boolean {
        return (x <= i && i < x + width) && (y <= j && j < y + height)
    }
}

@Files("/Day03.txt")
class Day03 : Puzzle<List<Fabric>, Int> {
    override fun parse(input: List<String>) = input.map {
        val parts = it.split(" ")

        Fabric(
            claim = parts[0].drop(1).toInt(),
            x = parts[2].split(",").first().toInt(),
            y = parts[2].split(",").last().dropLast(1).toInt(),
            width = parts[3].split("x").first().toInt(),
            height = parts[3].split("x").last().toInt(),
        )
    }

    override fun partOne(input: List<Fabric>): Int {
        val grid = Array(1000) { IntArray(1000) { 0 } }

        for (i in grid.indices) {
            for (j in grid[i].indices) {
                for (fabric in input) {
                    if (fabric.contains(i, j)) {
                        grid[i][j]++
                    }
                }
            }
        }

        return grid.sumOf { row -> row.count { it >= 2 } }
    }

    override fun partTwo(input: List<Fabric>): Int {
        return input.first { fabric ->
            input.all { other -> fabric == other || !overlap(fabric, other) }
        }.claim
    }

    private fun overlap(fabric: Fabric, other: Fabric): Boolean {

        // Check for non-overlapping conditions
        // If one rectangle is entirely to the left of the other
        if (fabric.x >= other.x + other.width || other.x >= fabric.x + fabric.width) {
            return false
        }


        // If one rectangle is entirely above the other
        if (fabric.y >= other.y + other.height || other.y >= fabric.y + fabric.height) {
            return false
        }


        // If none of the non-overlapping conditions are met, they must overlap
        return true
    }

}

fun main() {
    execute(Day03::class)
}
