package advent.of.code


@Files("/Day25.txt")
class Day25 : Puzzle<Day25.BluePrint, Int> {

    data class BluePrint(val startingState: Char, val steps: Int, val evaluations: List<Evaluation>)

    data class Evaluation(val key: String, val value: Char, val indexDelta: Int = -1, val nextState: Char = ' ')

    override fun parse(input: List<String>): BluePrint {
        val lines = input.toMutableList()
        val startingState = lines.removeFirst().removePrefix("Begin in state ").first()
        val steps = lines.removeFirst().removePrefix("Perform a diagnostic checksum after ").substringBefore(' ').toInt()

        val evaluations = mutableListOf<Evaluation>()
        var currentState = ' '

        lines.filter { it.isNotBlank() }.forEach { line ->
            val part = line.substringAfterLast(" ").dropLast(1)
            if ("In state" in line) {
                currentState = part.first()
            } else {
                val evaluation = when {
                    "If the current value" in line -> Evaluation(key = "$currentState-$part", value = part.last())
                    "Write the value" in line -> evaluations.removeLast().copy(value = part.last())
                    "Move one slot to the" in line -> evaluations.removeLast().copy(indexDelta = if (part == "left") -1 else 1)
                    "Continue with state" in line -> evaluations.removeLast().copy(nextState = part.last())
                    else -> throw Error("Unexpected line $line")
                }
                evaluations.add(evaluation)
            }
        }

        return BluePrint(
            startingState = startingState,
            steps = steps,
            evaluations = evaluations
        )
    }

    override fun partOne(input: BluePrint): Int {
        val byKey = input.evaluations.associateBy { it.key }

        val values = mutableMapOf<Int, Char>()
        var index = 0
        var state = input.startingState

        repeat(input.steps) {
            byKey["$state-${values.getOrDefault(index, 0)}"]?.let { evaluation ->
                values[index] = evaluation.value
                index += evaluation.indexDelta
                state = evaluation.nextState
            }
        }

        return values.values.count { it == '1' }
    }

    override fun partTwo(input: BluePrint): Int {
        val sentence = "néztek bele az „ártatlan lapocskába“, mint ahogy belenézetlen mondták ki rá a halálos itéletet a sajtó csupa 20–30 éves birái s egyben hóhérai."
        println(sentence.toByteArray(Charsets.UTF_8).size)
        println(sentence.length)

        return 0
    }

}

fun main() {
    execute(Day25::class)
}
