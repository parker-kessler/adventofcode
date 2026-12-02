package advent.of.code

@Files("/Day02.txt")
class Day02 : Puzzle<List<String>, String> {

    override fun parse(input: List<String>) = input

    override fun partOne(input: List<String>): String {
        var twos = 0L
        var threes = 0L
        input.forEach { line ->
            val counts = line.toList().groupingBy { it }.eachCount()
            if (counts.any { it.value == 2 }) twos++
            if (counts.any { it.value == 3 }) threes++
        }
        return (twos * threes).toString()
    }

    override fun partTwo(input: List<String>): String {

        for (i in input.indices) {
            for (j in i + 1 .. input.lastIndex) {
                val left = input[i]
                val right = input[j]

                val prefix = left.commonPrefixWith(right)
                val suffix = left.commonSuffixWith(right)

                if (prefix.length + suffix.length == left.length - 1) {
                    return prefix + suffix
                }
            }
        }

        return ""
    }

}

fun main() {
    execute(Day02::class)
}
