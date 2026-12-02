package advent.of.code

@Files("/Day18.txt")
class Day18 : Puzzle<List<Day18.Instruction>, Long> {

    sealed interface Instruction

    data class Snd(val register: Char) : Instruction
    data class Set(val register: Char, val value: String) : Instruction
    data class Add(val register: Char, val value: String) : Instruction
    data class Mul(val register: Char, val value: String) : Instruction
    data class Mod(val register: Char, val value: String) : Instruction
    data class Rcv(val register: Char) : Instruction
    data class Jgz(val value: String, val offset: String) : Instruction

    data class Program(
        val registers: MutableMap<Char, Long>,
        var index: Long = 0,
        val input: MutableList<Long> = mutableListOf(),
        val output: MutableList<Long> = mutableListOf(),
        var sendCount: Long = 0
    ) {
        fun isDeadlocked(instructions: List<Instruction>) = instructions[index.toInt()] is Rcv && input.isEmpty()
    }

    override fun parse(input: List<String>) = input.map {
        val parts = it.split(" ")
        when(parts.first()) {
            "snd" -> Snd(parts[1].single())
            "set" -> Set(parts[1].single(), parts[2])
            "add" -> Add(parts[1].single(), parts[2])
            "mul" -> Mul(parts[1].single(), parts[2])
            "mod" -> Mod(parts[1].single(), parts[2])
            "rcv" -> Rcv(parts[1].single())
            "jgz" -> Jgz(parts[1], parts[2])
            else -> throw IllegalArgumentException("Invalid input")
        }
    }

    override fun partOne(input: List<Instruction>): Long {
        val program = Program(
            registers = ('a'..'z').associateWith { 0L }.toMutableMap(),
        )
        while (program.index < input.size) {
            when (val i = input[(program.index++).toInt()]) {
                is Snd -> program.output.add(program.registers[i.register] ?: 0)
                is Set -> program.registers.computeIfPresent(i.register) { _, _ -> program.registers.translate(i.value) }
                is Add -> program.registers.computeIfPresent(i.register) { _, v -> v + program.registers.translate(i.value) }
                is Mul -> program.registers.computeIfPresent(i.register) { _, v -> v * program.registers.translate(i.value) }
                is Mod -> program.registers.computeIfPresent(i.register) { _, v -> v % program.registers.translate(i.value) }
                is Rcv -> if (program.registers.getOrDefault(i.register, 0) != 0L) break
                is Jgz -> if (program.registers.translate(i.value) > 0) program.index += (program.registers.translate(i.offset) - 1)
            }
        }
        return program.output.last()
    }

    private fun Map<Char, Long>.translate(value: String): Long {
        return value.toLongOrNull() ?: (this[value.first()] ?: 0L)
    }

    override fun partTwo(input: List<Instruction>): Long {
        val program0 = Program(
            registers = ('a'..'z').associateWith { 0L }.toMutableMap(),
            input = mutableListOf(),
            output = mutableListOf(),
        )
        val program1 = Program(
            registers = ('a'..'z').associateWith { 0L }.toMutableMap().apply { this['p'] = 1L },
            input = program0.output,
            output = program0.input
        )
        val queue = mutableListOf(program0, program1)
        while (queue.any { !it.isDeadlocked(input) }) {
            val p = queue.removeFirst()
            while (p.index < input.size) {
                when (val i = input[p.index.toInt()]) {
                    is Snd -> p.output.add(p.registers[i.register] ?: 0).also { p.sendCount++ }
                    is Set -> p.registers.computeIfPresent(i.register) { _, _ -> p.registers.translate(i.value) }
                    is Add -> p.registers.computeIfPresent(i.register) { _, v -> v + p.registers.translate(i.value) }
                    is Mul -> p.registers.computeIfPresent(i.register) { _, v -> v * p.registers.translate(i.value) }
                    is Mod -> p.registers.computeIfPresent(i.register) { _, v -> v % p.registers.translate(i.value) }
                    is Rcv -> {
                        if (p.input.isEmpty()) {
                            queue.add(p)
                            break
                        } else {
                            p.registers[i.register] = p.input.removeFirst()
                        }
                    }
                    is Jgz -> if (p.registers.translate(i.value) > 0) p.index += (p.registers.translate(i.offset) - 1)
                }
                p.index++
            }
        }
        return program1.sendCount
    }

}

fun main() {
    execute(Day18::class)
}
