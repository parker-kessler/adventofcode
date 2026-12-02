package advent.of.code

@Files("/Day10.txt")
class Day10 : Puzzle<List<Day10.Machine>, Int> {

    data class Machine(
        val diagram: Int,
        val buttons: List<Int>,
        val presses: List<Int>
    )

    data class State(
        val currentDiagram: Int,
        val count: Int,
    )

    override fun parse(input: List<String>): List<Machine> = input.map { line ->
        Machine(
            diagram = line.substringBefore("]").substringAfter("[").reversed().fold(0) { acc, c ->
                (acc shl 1) or when (c) {
                    '#' -> 1
                    '.' -> 0
                    else -> error("Invalid character: $c")
                }
            },
            buttons = "\\(([^)]*)\\)".toRegex().findAll(line).map { matches ->
                matches.value.drop(1).dropLast(1).split(',').map(String::toInt).fold(0) { acc, bitIndex ->
                    acc xor (1 shl bitIndex)
                }
            }.toList(),
            presses = "\\{([^)]*)}".toRegex().findAll(line).flatMap { matches ->
                matches.value.drop(1).dropLast(1).split(',').map(String::toInt)
            }.toList()
        )
    }

    override fun partOne(input: List<Machine>): Int = input.sumOf { findMinimumPressCount(it) }

    private fun findMinimumPressCount(machine: Machine): Int {
        val queue = mutableListOf(State(currentDiagram = 0, count = 0))
        val seen = mutableSetOf<Int>()

        while (true) {
            val state = queue.removeFirst()

            if (state.currentDiagram == machine.diagram) return state.count

            machine.buttons.map { state.currentDiagram xor it }
                .filter { seen.add(it) }
                .map { State(currentDiagram = it, count = state.count + 1) }
                .forEach { queue.add(it) }
        }
    }

    private fun findMinimum(machine: Machine): Int {
        val queue = mutableListOf(State(currentDiagram = 0, count = 0))
        val seen = mutableSetOf<Int>()

        var value = 0
        for (i in 0 until (1 shl machine.buttons.size)) {

        }

        while (true) {
            val state = queue.removeFirst()

            if (state.currentDiagram == machine.diagram) return state.count

            machine.buttons.map { state.currentDiagram xor it }
                .filter { seen.add(it) }
                .map { State(currentDiagram = it, count = state.count + 1) }
                .forEach { queue.add(it) }
        }
    }

    override fun partTwo(input: List<Machine>): Int {
        return 0
    }
}

fun main() {
    execute(Day10::class)
}
