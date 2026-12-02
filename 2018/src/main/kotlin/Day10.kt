package advent.of.code

@Files("/Day10.txt")
class Day10 : Puzzle<String, String> {

    override fun parse(input: List<String>) = input.first()

    override fun partOne(input: String): String {
        val lengths = input.split(",").map(String::toInt)
        val array = evaluate(lengths, 1)
        return (array[0] * array[1]).toString()
    }

    override fun partTwo(input: String): String {
        val lengths = input.map(Char::code) + listOf(17, 31, 73, 47, 23)
        val array = evaluate(lengths, 64).toList()
        return array.chunked(16).joinToString("") { chunk ->
            var first = chunk.first()
            chunk.drop(1).forEach {
                first = first xor it
            }
            val hex = Integer.toHexString(first)
            if (hex.length == 1) "0$hex" else hex
        }
    }

    private fun evaluate(lengths: List<Int>, times: Int): Array<Int> {
        val array = (0..255).toList().toTypedArray()
        var current = 0
        var skipSize = 0
        repeat(times) {
            lengths.forEach { length ->
                val queue = mutableListOf<Int>()
                repeat(length) { step ->
                    queue.add(array[(current + step) % array.size])
                }
                repeat(length) { step ->
                    array[(current + step) % array.size] = queue.removeLast()
                }
                current = (current + length + skipSize) % array.size
                skipSize++
            }
        }
        return array
    }

}

fun main() {
    execute(Day10::class)
}
