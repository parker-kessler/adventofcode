package advent.of.code

@Files("/Day08.txt")
class Day08 : Puzzle<List<Day08.Instruction>, Int> {

    data class Instruction(val register: String, val action: Action, val amount: Int, val conditionalRegister: String, val condition: Condition, val conditionalAmount: Int)

    enum class Action(val value: String) {
        INC("inc"),
        DEC("dec");

        companion object {
            val BY_VALUE = entries.associateBy(Action::value)
        }
    }

    enum class Condition(val value: String) {
        LESS_THAN("<"),
        LESS_THAN_OR_EQUAL("<="),
        EQUALS("=="),
        GREATER_THAN(">"),
        GREATER_THAN_OR_EQUAL(">="),
        NOT_EQUALS("!=");

        companion object {
            val BY_VALUE = entries.associateBy(Condition::value)
        }
    }

    override fun parse(input: List<String>) = input.map { line ->
        val parts = line.split(" ")
        Instruction(parts[0], Action.BY_VALUE.getValue(parts[1]), parts[2].toInt(), parts[4], Condition.BY_VALUE.getValue(parts[5]), parts[6].toInt())
    }

    override fun partOne(input: List<Instruction>): Int = evaluate(input).last()

    override fun partTwo(input: List<Instruction>): Int = evaluate(input).max()

    private fun evaluate(instructions: List<Instruction>): List<Int> {
        val registers = mutableMapOf<String, Int>()
        return instructions.map { instruction ->
            val conditionalRegister = registers.getOrPut(instruction.conditionalRegister) { 0 }
            val evaluation = when (instruction.condition) {
                Condition.LESS_THAN -> conditionalRegister < instruction.conditionalAmount
                Condition.LESS_THAN_OR_EQUAL -> conditionalRegister <= instruction.conditionalAmount
                Condition.EQUALS -> conditionalRegister == instruction.conditionalAmount
                Condition.GREATER_THAN -> conditionalRegister > instruction.conditionalAmount
                Condition.GREATER_THAN_OR_EQUAL -> conditionalRegister >= instruction.conditionalAmount
                Condition.NOT_EQUALS -> conditionalRegister != instruction.conditionalAmount
            }

            if (evaluation) {
                registers.compute(instruction.register) { _, v ->
                    when(instruction.action) {
                        Action.INC -> (v ?: 0) + instruction.amount
                        Action.DEC -> (v ?: 0) - instruction.amount
                    }
                }
            }

            registers.values.max()
        }
    }
}

fun main() {
    execute(Day08::class)
}
