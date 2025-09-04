package advent.of.code

@Files("/Day13.txt")
class Day13 : Puzzle<List<Pair<Int, Int>>, Int> {

    override fun parse(input: List<String>): List<Pair<Int, Int>> = input.map { line ->
        val numbers = "[0-9]+".toRegex().findAll(line).map { it.value.toInt() }.toList()
        numbers[0] to numbers[1]
    }

    override fun partOne(input: List<Pair<Int, Int>>): Int {
        return input.drop(1).filter { it.first % ( 2 * it.second - 2) == 0 }.sumOf { it.first * it.second }
    }

    override fun partTwo(input: List<Pair<Int, Int>>): Int {
        return (0..Int.MAX_VALUE).first { delay ->
            input.none { (it.first + delay) % (2 * it.second - 2) == 0 }
        }
    }

}

fun main() {
    execute(Day13::class)
}
