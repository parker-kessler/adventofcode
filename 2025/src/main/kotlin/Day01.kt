package advent.of.code

@Files("/Day01.txt")
class Day01 : Puzzle<List<Pair<Char, Int>>, Int> {
    override fun parse(input: List<String>): List<Pair<Char, Int>> = input.map {
        it.first() to it.drop(1).toInt()
    }

    override fun partOne(input: List<Pair<Char, Int>>): Int {
        var position = 50

        return input.count { (direction, count) ->
            position = (position + 100 + if (direction == 'L') -1 * count else count) % 100
            position == 0
        }
    }

    override fun partTwo(input: List<Pair<Char, Int>>): Int {
        var position = 50

        var zeroPosition = 0
        input.forEach { (direction, count) ->

            zeroPosition += (count / 100)

            val newPosition = position + (if (direction == 'L') -1 * count else count) % 100

            if (position != 0 && newPosition !in 1..99) {
                zeroPosition++
            }

            position = (newPosition + 100) % 100
        }
        return zeroPosition
    }

}

fun main() {
    execute(Day01::class)
}
