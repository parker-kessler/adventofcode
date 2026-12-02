package advent.of.code

import kotlin.math.min

@Files("/Day08.txt")
class Day08 : Puzzle<Day08.Input, Long> {

    data class Point(
        val x: Long,
        val y: Long,
        val z: Long
    ) {
        fun distanceTo(other: Point): Distance = Distance(
            left = this,
            right = other,
            length = listOf(x - other.x, y - other.y, z - other.z).sumOf { it * it }
        )
    }

    data class Distance(
        val left: Point,
        val right: Point,
        val length: Long
    )

    data class Input(
        val points: List<Point>,
        val distances: List<Distance>
    )

    override fun parse(input: List<String>): Input {
        val points = input.map { row ->
            val longs = row.split(",").map { it.toLong() }
            Point(longs[0], longs[1], longs[2])
        }

        val distances = points.flatMapIndexed { index, p1 ->
            points.subList(index + 1, points.size).map { p2 ->
                p1.distanceTo(p2)
            }
        }

        return Input(points, distances)
    }

    override fun partOne(input: Input): Long {
        val groupings = input.points.mapIndexed { index, point -> point to index }.toMap().toMutableMap()

        input.distances.sortedBy { it.length }.take(1000).forEach { circuit ->
            if (groupings[circuit.left] != groupings[circuit.right]) {
                groupings.entries.filter { it.value == groupings[circuit.right] }.forEach { (point, _) ->
                    groupings[circuit.left]?.let { groupings[point] = it }
                }
            }
        }

        return groupings.entries.groupingBy { it.value }.eachCount().values.sortedByDescending { it }.take(3)
            .reduce { acc, i -> acc * i }.toLong()
    }

    override fun partTwo(input: Input): Long {
        val groupings = input.points.mapIndexed { index, point -> point to index }.toMap().toMutableMap()

        val sorted = input.distances.sortedBy { it.length }.toMutableList()

        while (true) {
            val circuit = sorted.removeFirst()
            val leftId = groupings[circuit.left]!!
            val rightId = groupings[circuit.right]!!
            if (leftId != rightId) {
                val minId = min(leftId, rightId)
                groupings.entries.filter { it.value == leftId || it.value == rightId }.forEach { (point, _) ->
                    groupings[point] = minId
                }
            }

            if (groupings.all { it.value == 0 }) {
                return circuit.left.x * circuit.right.x
            }
        }
    }
}

fun main() {
    execute(Day08::class)
}
