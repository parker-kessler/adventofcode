package advent.of.code

@Files("/Day01.txt")
class Day01 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>) = input

    override fun partOne(input: List<String>): Int {
        return input.sumOf { convertToNumber(it) }
    }

    override fun partTwo(input: List<String>): Int {
        val seen = mutableSetOf<Int>()
        val numbers = input.map(::convertToNumber).toMutableList()

        var sum = 0
        while (seen.add(sum)) {
            val value = numbers.removeFirst()
            sum += value
            numbers.add(value)
        }
        return sum
    }

    private fun convertToNumber(item: String): Int {
        val number = item.drop(1).toInt()
        return if (item.first() == '+') number else number * -1
    }

}

fun main() {
    execute(Day01::class)
}
