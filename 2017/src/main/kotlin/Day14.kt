package advent.of.code

@Files("/Day14.txt")
class Day14 : Puzzle<String, Int> {

    override fun parse(input: List<String>) = input.first()

    override fun partOne(input: String): Int {
        return (0..127).sumOf { digit ->
            toHex("$input-$digit").sumOf { num -> Integer.toBinaryString(num.digitToInt(16)).count { it == '1' } }
        }
    }

    override fun partTwo(input: String): Int {
        val grid = (0..127).map { digit ->
            toHex("$input-$digit").toList().joinToString("") { num ->
                Integer.toBinaryString(num.digitToInt(16)).padStart(4, '0')
            }
        }
        var count = 0
        val seen = Array(128) { Array(128) { false } }
        for(i in 0..127) {
           for(j in 0..127) {
               if (!seen[i][j] && grid[i][j] == '1') {
                   count++
                   markSeen(seen, grid, i, j)
               }
           }
        }
        return count
    }

    private fun markSeen(seen: Array<Array<Boolean>>, grid: List<String>, i: Int, j: Int) {
        if (i < 0 || j < 0 || i >= 128 || j >= 128 || grid[i][j] == '0' || seen[i][j]) return

        seen[i][j] = true
        markSeen(seen, grid, i - 1, j)
        markSeen(seen, grid, i + 1, j)
        markSeen(seen, grid, i, j - 1)
        markSeen(seen, grid, i, j + 1)
    }

    private fun toHex(input: String): String {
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
    execute(Day14::class)
}
