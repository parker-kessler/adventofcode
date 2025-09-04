package advent.of.code

@Files("/Day01.txt", "/Test.txt")
class Day01 : Puzzle<String, Int> {

    override fun parse(input: List<String>) = input.first()

    override fun partOne(input: String): Int {
        return (input.zipWithNext() + (input.first() to input.last()))
            .filter { (a, b) -> a == b }
            .sumOf { (a, _) -> a.digitToInt() }
    }

    override fun partTwo(input: String): Int {
        return input.zip(input.drop(input.length / 2) + input.take(input.length / 2))
            .filter { (a, b) -> a == b }
            .sumOf { (a, _) -> a.digitToInt() }
    }

}

fun main() {
    execute(Day01::class)
}
