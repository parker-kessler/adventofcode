package advent.of.code

@Files("/Day09.txt")
class Day09 : Puzzle<List<Char>, Int> {

    sealed interface GroupOrGarbage
    data object Group : GroupOrGarbage
    data object Garbage : GroupOrGarbage

    data class Analysis(val groups: Int, val garbage: Int)

    override fun parse(input: List<String>) = input.first().toList()

    override fun partOne(input: List<Char>): Int = analyze(input).groups

    override fun partTwo(input: List<Char>): Int = analyze(input).garbage

    private fun analyze(input: List<Char>): Analysis {
        val list = mutableListOf<GroupOrGarbage>(Group)
        var index = 0
        var groups = 0
        var garbage = 0
        while (index < input.size) {
            when (list.last()) {
                Garbage -> when (input[index++]) {
                    '!' -> index++
                    '>' -> list.removeLast()
                    else -> garbage++
                }
                Group -> when (input[index++]) {
                    '{' -> list.add(Group)
                    '}' -> list.removeLast().also { groups += list.size }
                    '<' -> list.add(Garbage)
                }
            }
        }
        return Analysis(groups = groups, garbage = garbage)
    }

}

fun main() {
    execute(Day09::class)
}
