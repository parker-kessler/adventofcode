package advent.of.code

@Files("/Day03.txt")
class Day03 : Puzzle<List<String>, Int> {

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        return input.count { password ->
            if (password.length < 4) return@count false
            if (password.length > 12) return@count false
            if (password.none { it.isDigit() }) return@count false
            if (password.none { it.isUpperCase() }) return@count false
            if (password.none { it.isLowerCase() }) return@count false
            if (password.none { it.code > 127 }) return@count false

            true
        }
    }

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day03::class)
}
