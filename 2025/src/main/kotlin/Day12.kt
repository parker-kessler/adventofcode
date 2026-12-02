package advent.of.code

@Files("/Day12.txt")
class Day12 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>) = input

    override fun partOne(input: List<String>): Int {
        val shapes = input.take(30).chunked(5).map { it.drop(1).dropLast(1) }.map { lines ->
            lines.sumOf { line ->
                line.count { it == '#' }
            }
        }

        return input.drop(30).count { region ->
            val availableArea = region.substringBefore(":").split("x").map(String::toInt).reduce(Int::times)
            val presentArea = region.split(" ").drop(1).mapIndexed { index, amount ->
                shapes[index] * amount.toInt()
            }.sum()

            presentArea <= availableArea
        }
    }

    override fun partTwo(input: List<String>) = 0

}

fun main() {
    execute(Day12::class)
}
