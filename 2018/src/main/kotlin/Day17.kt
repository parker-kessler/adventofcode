package advent.of.code

@Files("/Day17.txt", "/Test.txt")
class Day17 : Puzzle<Int, Int> {

    override fun parse(input: List<String>): Int = input.first().toInt()

    override fun partOne(input: Int): Int {
        val list = mutableListOf(0)
        var index = 0
        repeat(2017) { amount ->
            index += input
            index %= list.size
            list.add(++index, amount + 1)
        }
        return list[index + 1]
    }

    override fun partTwo(input: Int): Int {
        val list = mutableListOf(0)
        var index = 0
        repeat(50_000_000) { amount ->
            index += input
            index %= list.size
            list.add(++index, amount + 1)
        }
        return list[list.indexOf(0) + 1]
    }

}

fun main() {
    execute(Day17::class)
}
