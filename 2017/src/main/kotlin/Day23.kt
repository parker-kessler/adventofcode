package advent.of.code

@Files("/Day23.txt")
class Day23 : Puzzle<List<Day23.Instruction>, Long> {

    sealed interface Instruction

    data class Set(val register: Char, val value: String) : Instruction
    data class Sub(val register: Char, val value: String) : Instruction
    data class Mul(val register: Char, val value: String) : Instruction
    data class Jnz(val register: String, val offset: Int) : Instruction

    data class Program(
        val registers: MutableMap<Char, Long>,
        var index: Long = 0,
        var mulCount: Long = 0,
    )

    override fun parse(input: List<String>) = input.map {
        val parts = it.split(" ")
        when(parts.first()) {
            "set" -> Set(parts[1].single(), parts[2])
            "sub" -> Sub(parts[1].single(), parts[2])
            "mul" -> Mul(parts[1].single(), parts[2])
            "jnz" -> Jnz(parts[1], parts[2].toInt())
            else -> throw IllegalArgumentException("Invalid input")
        }
    }

    override fun partOne(input: List<Instruction>): Long {
        val program = Program(
            registers = ('a'..'h').associateWith { 0L }.toMutableMap(),
        )
        while (program.index < input.size) {
            when (val i = input[(program.index++).toInt()]) {
                is Set -> program.registers.computeIfPresent(i.register) { _, _ -> program.registers.translate(i.value) }
                is Sub -> program.registers.computeIfPresent(i.register) { _, v -> v - program.registers.translate(i.value) }
                is Mul -> program.registers.computeIfPresent(i.register) { _, v -> v * program.registers.translate(i.value) }.also { program.mulCount++ }
                is Jnz -> if (program.registers.translate(i.register) != 0L) program.index += (i.offset - 1)
            }
        }
        return program.mulCount
    }

    private fun Map<Char, Long>.translate(value: String): Long {
        return value.toLongOrNull() ?: (this[value.first()] ?: 0L)
    }

    override fun partTwo(input: List<Instruction>): Long {
        val program = Program(
            registers = ('a'..'h').associateWith { 0L }.toMutableMap().apply { this['a'] = 1L },
        )
        while (program.index < input.size) {
            when (val i = input[(program.index++).toInt()]) {
                is Set -> program.registers.computeIfPresent(i.register) { _, _ -> program.registers.translate(i.value) }
                is Sub -> program.registers.computeIfPresent(i.register) { _, v -> v - program.registers.translate(i.value) }
                is Mul -> program.registers.computeIfPresent(i.register) { _, v -> v * program.registers.translate(i.value) }.also { program.mulCount++ }
                is Jnz -> if (program.registers.translate(i.register) != 0L) program.index += (i.offset - 1)
            }
        }
        return program.registers['h'] ?: 0
    }

}

fun main() {
    execute(Day23::class)
}
