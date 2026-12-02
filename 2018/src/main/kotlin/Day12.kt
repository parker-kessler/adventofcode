package advent.of.code

@Files("/Day12.txt")
class Day12 : Puzzle<List<Day12.Program>, Int> {

    data class Program(val name: Int, val friends: List<Int>)

    override fun parse(input: List<String>): List<Program> = input.map { line ->
        val nums = "[0-9]+".toRegex().findAll(line).map { it.value.toInt() }.toList()
        Program(nums.first(), nums.drop(1))
    }

    override fun partOne(input: List<Program>): Int {
        val byName = input.associateBy { it.name }
        val seen = mutableSetOf<Int>()
        val queue = mutableListOf(0)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            if (seen.add(current)) {
                byName[current]?.friends?.let { queue.addAll(it) }
            }
        }
        return seen.size
    }

    override fun partTwo(input: List<Program>): Int = countGroups(input.associateBy { it.name }.toMutableMap())

    private fun countGroups(programsByName: MutableMap<Int, Program>): Int {
        if (programsByName.isEmpty()) return 0

        val seen = mutableSetOf<Int>()
        val queue = mutableListOf(programsByName.keys.first())
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            if (seen.add(current)) {
                programsByName.remove(current)?.let { queue.addAll(it.friends) }
            }
        }
        return countGroups(programsByName) + 1
    }
}

fun main() {
    execute(Day12::class)
}
