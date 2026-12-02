package advent.of.code

@Files("/Day04.txt")
class Day04 : Puzzle<List<MutableList<Char>>, Long> {

    companion object {
        private const val BORDER = '!'
        private const val PAPER = '@'
        private const val REMOVED = 'X'
        private val directions: List<Pair<Int, Int>> = arrayListOf(0 to 1, 0 to -1, 1 to 0, -1 to 0, -1 to -1, -1 to 1, 1 to -1, 1 to 1)
    }

    override fun parse(input: List<String>): List<MutableList<Char>> {
        val horizontalBorder = MutableList(input.first().length + 2) { BORDER }
        return listOf(horizontalBorder) + input.map { listOf(BORDER) + it.toList() + BORDER }.map { it.toMutableList() } + listOf(horizontalBorder)
    }

    override fun partOne(input: List<MutableList<Char>>): Long {
        var sum = 0L
        for (i in input.indices) {
            for (j in input[i].indices) {
                if (input.canRemove(i, j)) sum++
            }
        }
        return sum
    }

    override fun partTwo(input: List<MutableList<Char>>): Long {
        var sum = 0L
        do {
            var removed = false
            for (i in input.indices) {
                for (j in input[i].indices) {
                    if (input.canRemove(i, j)) {
                        input[i][j] = REMOVED
                        removed = true
                        sum++
                    }
                }
            }
        } while (removed)
        return sum
    }

    private fun List<MutableList<Char>>.canRemove(i: Int, j: Int): Boolean {
        return this[i][j] == PAPER && directions.count { (l, r) -> this[i + l][j + r] == PAPER } < 4
    }

}

fun main() {
    execute(Day04::class)
}
