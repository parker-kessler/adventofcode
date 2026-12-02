package advent.of.code

@Files("/Day11.txt")
class Day11 : Puzzle<Map<String, List<String>>, Long> {

    companion object {
        const val YOU = "you"
        const val OUT = "out"

        const val SVR = "svr"
        const val DAC = "dac"
        const val FFT = "fft"
    }

    override fun parse(input: List<String>): Map<String, List<String>> = input.associate {
        val parts = it.split(' ')
        parts[0].dropLast(1) to parts.drop(1)
    }

    override fun partOne(input: Map<String, List<String>>): Long =  countPaths(YOU, OUT, input, mutableMapOf())

    override fun partTwo(input: Map<String, List<String>>): Long = listOf(
        countPaths(SVR, FFT, input, mutableMapOf()),
        countPaths(FFT, DAC, input, mutableMapOf()),
        countPaths(DAC, OUT, input, mutableMapOf())
    ).reduce(Long::times)

    private fun countPaths(current: String, end: String, byName: Map<String, List<String>>, seen: MutableMap<String, Long>): Long {
        return if (current == end) 1 else seen.getOrPut(current) {
            byName[current].orEmpty().sumOf { countPaths(it, end, byName, seen) }
        }
    }

}

fun main() {
    execute(Day11::class)
}
