package advent.of.code

import java.awt.Polygon
import java.awt.Rectangle
import kotlin.math.abs
import kotlin.math.min

@Files("/Day09.txt")
class Day09 : Puzzle<List<Pair<Int, Int>>, Long> {

    data class Square(val p1: Pair<Int, Int>, val p2: Pair<Int, Int>, val area: Long)

    override fun parse(input: List<String>): List<Pair<Int, Int>> = input.map { line ->
        line.split(",").map { it.toInt() }.let { it.first() to it.last() }
    }

    override fun partOne(input: List<Pair<Int, Int>>): Long {
        return input.flatMapIndexed { index, p1 ->
            input.subList(index + 1, input.size).map { p2 ->
                countSquare(p1, p2)
            }
        }.max()
    }

    override fun partTwo(input: List<Pair<Int, Int>>): Long {
        val polygon = Polygon()
        input.forEach { (x, y) -> polygon.addPoint(x, y) }

        val pointSet = input.toSet()

        var bestRectangle: List<Pair<Int, Int>>? = null
        var bestArea = 0

        for (i in input.indices) {
            val (x1, y1) = input[i]
            for (j in i + 1 until input.size) {
                val (x2, y2) = input[j]

                // Must be diagonal corners of an axis-aligned rectangle
                if (x1 == x2 || y1 == y2) continue

                val left = minOf(x1, x2)
                val right = maxOf(x1, x2)
                val bottom = minOf(y1, y2)
                val top = maxOf(y1, y2)

                // The other two corners must exist
                if (!pointSet.contains(left to top)) continue
                if (!pointSet.contains(right to bottom)) continue

                val area = (right - left) * (top - bottom)
                if (area <= bestArea) continue

                val corners = listOf(left to bottom, left to top, right to bottom, right to top)
                if (corners.all { containsOrTouches(polygon, it.first, it.second) }) {
                    bestArea = area
                    bestRectangle = corners
                }
            }
        }

        return bestArea.toLong()
    }

    private fun countSquare(p1: Pair<Int, Int>, p2: Pair<Int, Int>): Long {
        return 1L * (1 + abs(p1.first - p2.first)) * (1 + abs(p1.second - p2.second))
    }

    private fun containsOrTouches(polygon: Polygon, x: Int, y: Int): Boolean {
        val px = x.toDouble()
        val py = y.toDouble()
        val eps = 1e-9

        return polygon.contains(px, py) ||
                polygon.contains(px + eps, py + eps) ||
                polygon.contains(px - eps, py - eps)
    }

}

fun main() {
    execute(Day09::class)
}
