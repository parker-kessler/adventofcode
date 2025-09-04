package advent.of.code

@Files("/Day02.txt")
class Day02 : Puzzle<List<List<Int>>, Int> {

    override fun parse(input: List<String>): List<List<Int>> = input.map { line ->
        "[0-9]+".toRegex().findAll(line).map { it.value.toInt() }.toList()
    }

    override fun partOne(input: List<List<Int>>): Int {
        return input.sumOf { it.max() - it.min() }
    }

    override fun partTwo(input: List<List<Int>>): Int {
        return input.sumOf { nums ->
            nums.forEachIndexed { index, left ->
                nums.drop(index).forEach { right ->
                    if (left > right && left % right == 0) {
                        return@sumOf left / right
                    } else if (right > left && right % left == 0) {
                        return@sumOf right / left
                    }
                }
            }
            0
        }
    }

}

fun main() {
    execute(Day02::class)
}
