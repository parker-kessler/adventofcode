package advent.of.code

@Files("/Day24.txt", "/Test.txt")
class Day24 : Puzzle<List<Day24.Component>, Int> {

    data class Component(val left: Int, val right: Int)

    override fun parse(input: List<String>): List<Component> = input.map { line ->
        val ints = line.split("/").map { it.toInt() }
        Component(ints.first(), ints.last())
    }

    override fun partOne(input: List<Component>): Int {
        val used = Array(input.size) { false }

        var max = 0
        input.forEachIndexed { index, component ->
            used[index] = true
            max = maxOf(max, component.left + component.right + findMax(component.left, input, used))
            max = maxOf(max, component.left + component.right + findMax(component.right, input, used))
            used[index] = false
        }
        return max
    }

    private fun findMax(port: Int, components: List<Component>, used: Array<Boolean>): Int {
        var max = 0
        components.forEachIndexed { index, component ->
            if (!used[index]) {
                if (component.left == port) {
                    used[index] = true
                    max = maxOf(max, component.left + component.right + findMax(component.right, components, used))
                    used[index] = false
                }
                if (component.right == port) {
                    used[index] = true
                    max = maxOf(max, component.left + component.right + findMax(component.left, components, used))
                    used[index] = false
                }
            }
        }
        return max
    }

    override fun partTwo(input: List<Component>): Int {
        return 0
    }


}

fun main() {
    execute(Day24::class)
}
