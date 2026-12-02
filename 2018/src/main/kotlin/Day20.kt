package advent.of.code

import kotlin.math.abs

@Files("/Day20.txt")
class Day20 : Puzzle<List<Day20.Particle>, Int> {

    data class Particle(val number: Int, val position: List<Long>, val velocity: List<Long>, val acceleration: List<Long>) {

        fun move(): Particle {
            val newVelocity = velocity.zip(acceleration).map { (a, b) -> a + b }
            val newPosition = newVelocity.zip(position).map { (a, b) -> a + b }
            return Particle(number, newPosition, newVelocity, acceleration)
        }
    }

    override fun parse(input: List<String>): List<Particle> = input.mapIndexed{ index, line ->
        val parts = line.split(" ")
        Particle(index, getTri(parts[0]), getTri(parts[1]), getTri(parts[2]))
    }

    private fun getTri(part: String): List<Long> = part.substringAfter('<').substringBefore('>')
        .split(',')
        .map { it.toLong() }

    override fun partOne(input: List<Particle>): Int {
        var particles = input
        repeat(1000) {
            particles = particles.map { it.move() }
        }
        return particles.minBy { particle -> particle.position.sumOf { abs(it) } }.number
    }

    override fun partTwo(input: List<Particle>): Int {
        var particles = input
        repeat(1000) {
            particles = particles.map { it.move() }.groupBy { it.position }.filter { it.value.size == 1 }.flatMap { it.value }
        }
        return particles.size
    }

}

fun main() {
    execute(Day20::class)
}
