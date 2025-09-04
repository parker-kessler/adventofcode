package advent.of.code

@Files("/Day07.txt")
class Day07 : Puzzle<List<Day07.Program>, String> {

    data class Program(val name: String, val amount: Int, val children: List<String>)

    override fun parse(input: List<String>) = input.map { line ->
        val childSplit = line.split(" -> ")
        val nameSplit = childSplit[0].split(" ")

        Program(
            name = nameSplit[0],
            amount = nameSplit[1].removePrefix("(").removeSuffix(")").toInt(),
            children = if (childSplit.size == 2) childSplit[1].split(",").map { it.trim() } else emptyList()
        )
    }

    override fun partOne(input: List<Program>): String {
        val map = mutableMapOf<String, String>()
        input.forEach { program ->
            program.children.forEach { child ->
                map[child] = program.name
            }
        }
        return findRoot(map)
    }

    private fun findRoot(map: Map<String, String>): String {
        var current = map.keys.first()
        while (current in map) {
            map[current]?.let { current = it }
        }
        return current
    }

    override fun partTwo(input: List<Program>): String {
        val byName = input.associateBy { it.name }
        val sums = mutableMapOf<String, Int>()
        val queue = input.toMutableList()
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()

            if (current.children.all { it in sums }) {
                val localSums = current.children.mapNotNull { sums[it] }
                if (localSums.any { it != localSums.first() }) {
                    val (groupA, groupB) = current.children.zip(localSums).partition { it.second == localSums.first() }
                    return if (groupA.size == 1) {
                        (byName[groupA.first().first]?.amount ?: 0) - (groupA.first().second - groupB.first().second)
                    } else {
                        (byName[groupB.first().first]?.amount ?: 0) - (groupB.first().second - groupA.first().second)
                    }.toString()
                }
                sums[current.name] = localSums.sum() + current.amount
            } else {
                queue.add(current)
            }
        }

        return ""
    }
}

fun main() {
    execute(Day07::class)
}
