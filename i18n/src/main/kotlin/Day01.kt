package advent.of.code

@Files("/Day01.txt")
class Day01 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int = input.map {
        val sms = it.toByteArray().size <= 160
        val twitter = it.length <= 140

        when {
            sms && twitter -> 13
            sms -> 11
            twitter -> 7
            else -> 0
        }
    }.sum()

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day01::class)
}
