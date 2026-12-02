package advent.of.code

@Files("/Day16.txt")
class Day16 : Puzzle<List<Day16.Instruction>, String> {

    sealed interface Instruction

    data class Spin(val x: Int) : Instruction
    data class Exchange(val a: Int, val b: Int) : Instruction
    data class Partner(val a: Char, val b: Char) : Instruction

    override fun parse(input: List<String>): List<Instruction> = input.first().split(",").map { instruction ->
        val nums = "[0-9]+".toRegex().findAll(instruction).map { it.value.toInt() }.toList()
        when(instruction.first()) {
            's' -> Spin(x = nums[0])
            'x' -> Exchange(a = nums[0], b = nums[1])
            'p' -> Partner(instruction[1], instruction[3])
            else -> error("Unknown instruction")
        }
    }

    override fun partOne(input: List<Instruction>): String = evaluate(input, 1)

    override fun partTwo(input: List<Instruction>): String = evaluate(input, 1000000000)

    private fun evaluate(instructions: List<Instruction>, times: Int): String {
        var programs = ('a'..'p').joinToString("")
        val cycleSize = findCycleSize(instructions, programs)
        val remainder = times % cycleSize
        repeat(remainder) {
            programs = evaluate(instructions, programs)
        }
        return programs
    }

    private fun findCycleSize(instructions: List<Instruction>, target: String): Int {
        var size = 0
        var current = target
        do {
            size++
            current = evaluate(instructions, current)
        } while (current != target)
        return size
    }

    private fun evaluate(instructions: List<Instruction>, start: String): String {
        var current = start
        instructions.forEach { instruction ->
            current = when (instruction) {
                is Spin -> current.takeLast(instruction.x) + current.take(start.length - instruction.x)
                is Exchange -> exchange(current, instruction.a, instruction.b)
                is Partner -> exchange(current, current.indexOf(instruction.a), current.indexOf(instruction.b))
            }
        }
        return current
    }

    private fun exchange(programs: String, a: Int, b: Int): String {
        val array = programs.toCharArray()
        array[a] = programs[b]
        array[b] = programs[a]
        return String(array)
    }

}

fun main() {
    execute(Day16::class)
}
