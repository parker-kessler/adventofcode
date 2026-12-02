package advent.of.code

@Files("/Day05.txt")
class Day05 : Puzzle<String, Int> {

    override fun parse(input: List<String>) = input.first()

    override fun partOne(input: String): Int = shortestPolymer(input)

    override fun partTwo(input: String): Int {
        return ('a'..'z').minOf { letter ->
            shortestPolymer(input.filter { c -> !c.equals(letter, ignoreCase = true) })
        }
    }

    private fun shortestPolymer(input: String): Int {
        val letters = input.toMutableList()
        val deletion = mutableListOf<Int>()
        do {
            deletion.reversed().forEach { letters.removeAt(it) }
            deletion.clear()

            var i = 0
            while (++i < letters.lastIndex) {
                if (letters[i] != letters[i + 1] && letters[i].equals(letters[i + 1], ignoreCase = true)) {
                    deletion.addAll(listOf(i, i++))
                }
            }
        } while (deletion.isNotEmpty())

        return letters.size
    }

}

fun main() {
    execute(Day05::class)
}
