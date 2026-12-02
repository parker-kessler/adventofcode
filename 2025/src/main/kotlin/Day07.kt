package advent.of.code

@Files("/Day07.txt")
class Day07 : Puzzle<List<String>, Long> {

    companion object {
        const val START = 'S'
        const val SPLIT = '^'
    }

    override fun parse(input: List<String>) = input

    override fun partOne(input: List<String>): Long {
        return count(input, 1, input.first().indexOfFirst { it == START }, mutableSetOf())
    }

    private fun count(input: List<String>, row: Int, column: Int, seen: MutableSet<Pair<Int, Int>>): Long {
        if (row == input.size || !seen.add(row to column)) return 0

        return if (input[row][column] == SPLIT) {
            1 + count(input, row + 1, column - 1, seen) + count(input, row + 1, column + 1, seen)
        } else {
            count(input, row + 1, column, seen)
        }
    }

    override fun partTwo(input: List<String>): Long {
        return split(input, 1, input.first().indexOfFirst { it == START }, mutableMapOf())
    }

    private fun split(input: List<String>, row: Int, column: Int, seen: MutableMap<Pair<Int, Int>, Long>): Long {
        if (row == input.size) return 1

        return seen.getOrPut(row to column) {
            return@getOrPut if (input[row][column] == SPLIT) {
                split(input, row + 1, column - 1, seen) + split(input, row + 1, column + 1, seen)
            } else {
                split(input, row + 1, column, seen)
            }
        }
    }

}

fun main() {
    execute(Day07::class)
}
