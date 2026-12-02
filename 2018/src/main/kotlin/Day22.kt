package advent.of.code

@Files("/Day22.txt", "/Test.txt")
class Day22 : Puzzle<Set<Pair<Int, Int>>, Int> {

    enum class Direction(val dx: Int, val dy: Int) {
        UP(0, 1),
        DOWN(0, -1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        fun turnLeft() = when (this) {
            UP -> LEFT
            LEFT -> DOWN
            DOWN -> RIGHT
            RIGHT -> UP
        }

        fun turnRight() = when (this) {
            UP -> RIGHT
            RIGHT -> DOWN
            DOWN -> LEFT
            LEFT -> UP
        }

        fun opposite() = when (this) {
            UP -> DOWN
            DOWN -> UP
            LEFT -> RIGHT
            RIGHT -> LEFT
        }
    }

    enum class State {
        CLEAN,
        WEAKENED,
        INFECTED,
        FLAGGED,
    }

    companion object {
        const val INFECTED = '#'
    }

    override fun parse(input: List<String>): Set<Pair<Int, Int>> {
        val mid = input.size / 2
        val pairs = mutableSetOf<Pair<Int, Int>>()
        input.forEachIndexed { y, line ->
            line.forEachIndexed { x, c ->
                if (c == INFECTED) {
                    pairs.add(x - mid to input.size - 1 - y - mid)
                }
            }
        }
        return pairs
    }

    override fun partOne(input: Set<Pair<Int, Int>>): Int {
        val infected = input.toMutableSet()
        var (x, y) = 0 to 0
        var direction = Direction.UP
        var bursts = 0
        repeat(10_000) {
            direction = if (infected.remove(x to y)) {
                direction.turnRight()
            } else {
                infected.add(x to y)
                bursts++
                direction.turnLeft()
            }
            x += direction.dx
            y += direction.dy
        }
        return bursts
    }

    override fun partTwo(input: Set<Pair<Int, Int>>): Int {
        val states = input.associateWith { State.INFECTED }.toMutableMap()
        var (x, y) = 0 to 0
        var direction = Direction.UP
        var bursts = 0
        repeat(10_000_000) {
            val current = states.getOrPut(x to y) { State.CLEAN }

            direction = when (current) {
                State.CLEAN -> direction.turnLeft()
                State.WEAKENED -> direction
                State.INFECTED -> direction.turnRight()
                State.FLAGGED -> direction.opposite()
            }

            if (State.INFECTED == states.compute(x to y) { _, v ->
                when (v) {
                    null, State.CLEAN -> State.WEAKENED
                    State.WEAKENED -> State.INFECTED
                    State.INFECTED -> State.FLAGGED
                    State.FLAGGED -> State.CLEAN
                }
            }) bursts++

            x += direction.dx
            y += direction.dy
        }
        return bursts
    }

}

fun main() {
    execute(Day22::class)
}
