package advent.of.code

import advent.of.code.Day06.Equation.Operand.ADD
import advent.of.code.Day06.Equation.Operand.MULTIPLY

@Files("/Day06.txt")
class Day06 : Puzzle<List<String>, Long> {

    data class Equation(
        val numbers: MutableList<Long> = mutableListOf(),
        val operand: Operand
    ) {
        fun result(): Long = numbers.reduce { accumulator, element ->
            when (operand) {
                ADD -> accumulator + element
                MULTIPLY -> accumulator * element
            }
        }

        enum class Operand(val char: Char) {
            ADD('+'), MULTIPLY('*')
        }
    }

    override fun parse(input: List<String>) = input

    override fun partOne(input: List<String>): Long {
        val numbers = input.dropLast(1).map { nums -> splitOnWhitespace(nums).filter { it.isNotBlank() }.map { it.toLong() } }
        return splitOnWhitespace(input.last()).mapIndexed { index, s ->
            Equation(
                numbers = numbers.map { it[index] }.toMutableList(),
                operand = Equation.Operand.entries.first { it.char == s.first() }
            )
        }.sumOf { it.result() }
    }

    private fun splitOnWhitespace(input: String): List<String> = input.split("\\s+".toRegex())

    override fun partTwo(input: List<String>): Long {
        var index = 0
        val equations = mutableListOf<Equation>()

        while (index <= input.maxOf { it.length }) {
            if (index in input.last().indices && input.last()[index] != ' ') {
                equations.add(Equation(operand = Equation.Operand.entries.first { it.char == input.last()[index] }))
            }

            val sb = StringBuilder()
            input.dropLast(1)
                .filter { index in it.indices && it[index].isDigit() }
                .forEach { sb.append(it[index]) }
            if (sb.isNotEmpty()) {
                equations.last().numbers.add(sb.toString().toLong())
            }

            index++
        }

        return equations.sumOf { it.result() }
    }

}

fun main() {
    execute(Day06::class)
}
