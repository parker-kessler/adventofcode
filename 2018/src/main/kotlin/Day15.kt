package advent.of.code

@Files("/Day15.txt")
class Day15 : Puzzle<Pair<Long, Long>, Int> {
    override fun parse(input: List<String>): Pair<Long, Long> {
        val generatorA = "[0-9]+".toRegex().findAll(input.first()).map { it.value.toLong() }.first()
        val generatorB = "[0-9]+".toRegex().findAll(input.last()).map { it.value.toLong() }.first()

        return generatorA to generatorB
    }

    companion object {
        const val GENERATOR_A_FACTOR = 16807
        const val GENERATOR_B_FACTOR = 48271
        const val MOD = 2147483647
    }

    override fun partOne(input: Pair<Long, Long>): Int {
        var (generatorA, generatorB) = input
        var matches = 0
        repeat(40_000_000) {
            generatorA = (generatorA * GENERATOR_A_FACTOR) % MOD
            generatorB = (generatorB * GENERATOR_B_FACTOR) % MOD
            if (generatorA.lastSixteen() == generatorB.lastSixteen()) {
                matches++
            }
        }
        return matches
    }

    override fun partTwo(input: Pair<Long, Long>): Int {
        var (generatorA, generatorB) = input
        var matches = 0
        repeat(5_000_000) {
            do {
                generatorA = (generatorA * GENERATOR_A_FACTOR) % MOD
            } while (generatorA % 4 != 0L)
            do {
                generatorB = (generatorB * GENERATOR_B_FACTOR) % MOD
            } while (generatorB % 8 != 0L)

            if (generatorA.lastSixteen() == generatorB.lastSixteen()) {
                matches++
            }
        }
        return matches
    }

    private fun Long.lastSixteen(): String = Integer.toBinaryString(toInt()).padStart(16, '0').takeLast(16)
}

fun main() {
    execute(Day15::class)
}
