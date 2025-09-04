package advent.of.code

@Files("/Day19.txt")
class Day19 : Puzzle<List<List<Char>>, String> {

    enum class Direction(val dx: Int, val dy: Int) {
        UP(-1, 0),
        DOWN(1, 0),
        LEFT(0, -1),
        RIGHT(0, 1);

        fun turnDirections() = when (this) {
            UP, DOWN -> listOf(LEFT, RIGHT)
            LEFT, RIGHT -> listOf(UP, DOWN)
        }
    }

    companion object {
        private const val SPACE = ' '
        private const val TURN = '+'
        private const val VERTICAL = '|'
        private const val HORIZONTAL = '-'
        private val LINES = listOf(VERTICAL, HORIZONTAL)
    }

    override fun parse(input: List<String>): List<List<Char>> {
        val maxLength = input.maxOf { it.length }
        return input.map { it.padEnd(maxLength, ' ').toList() }
    }

    override fun partOne(input: List<List<Char>>): String = findPathToLength(input).first

    override fun partTwo(input: List<List<Char>>): String = findPathToLength(input).second.toString()

    private fun findPathToLength(input: List<List<Char>>): Pair<String, Int> {
        var (x, y) = findStart(input)
        var direction = Direction.DOWN
        var path = ""
        var length = 0
        while (true) {
            when (input[x][y]) {
                SPACE -> break
                TURN -> direction = direction.turnDirections().first { input[x + it.dx][y + it.dy] != SPACE }
                !in LINES -> path += input[x][y]
            }
            x += direction.dx
            y += direction.dy
            length++
        }
        return path to length
    }

    private fun findStart(grid: List<List<Char>>): Pair<Int, Int> {
        return grid[0].indices.first { grid[0][it] == VERTICAL }.let { 0 to it }
    }

}

fun main() {
    execute(Day19::class)
}
