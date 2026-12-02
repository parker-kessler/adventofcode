package advent.of.code

import java.util.Locale
import kotlin.math.abs

@Files("/Day11.txt")
class Day11 : Puzzle<List<Day11.Direction>, Int> {

    enum class Direction(val dq: Int, val dr: Int, val ds: Int) {
        NW(-1, 0, 1),
        N(0, -1, 1),
        NE(1, -1, 0),
        SW(-1, 1, 0),
        S(0, 1, -1),
        SE(1, 0, -1)
    }

    data class Cube(val q: Int, val r: Int, val s: Int) {
        operator fun plus(direction: Direction) = Cube(q + direction.dq, r + direction.dr, s + direction.ds)
        fun distance(): Int = (abs(q) + abs(r) + abs(s)) / 2
    }

    override fun parse(input: List<String>) = input.first().split(",").map { Direction.valueOf(it.uppercase(Locale.getDefault())) }

    override fun partOne(input: List<Direction>): Int {
        return input.fold(Cube(0, 0, 0)) { cube, direction -> cube + direction }.distance()
    }

    override fun partTwo(input: List<Direction>): Int {
        var max = 0
        input.fold(Cube(0, 0, 0)) { cube, direction -> (cube + direction).also { max = maxOf(max, it.distance()) } }
        return max
    }

}

fun main() {
    execute(Day11::class)
}
