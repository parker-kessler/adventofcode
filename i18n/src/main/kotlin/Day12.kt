package advent.of.code

import java.text.Collator
import java.text.RuleBasedCollator



@Files("/Test.txt")
class Day12 : Puzzle<List<Day12.Employee>, String> {

    data class Employee(val firstName: String, val lastName: String, val number: String)

    override fun parse(input: List<String>): List<Employee> = input.map { line ->
        val parts = line.split(":")
        val name = parts[0].split(",")

        Employee(firstName = name[1].trim(), lastName = name[0].trim(), number = parts[1].trim())
    }

    override fun partOne(input: List<Employee>): String {
        val lastNames = input.map { it.lastName }

        val sorted = lastNames.sortedWith(RuleBasedCollator(rules))

        println(sorted.joinToString("\n"))

        return "\u00E6"
    }

    var rulesOne = ""

    val rules = "< æ = ae, Æ = AE < ø = o, Ø = O" +
            ", a, A < b, B < c, C < d, D < e, E < f, F < g, G < h, H < i, I" +
            "< j, J < k, K < l, L < m, M < n, N < o, O < p, P < q, Q < r, R" +
            "< s, S < t, T < u, U < v, V < w, W < x, X < y, Y < z, Z"
//            "< \u00E6 = ae," +       // Latin letter ae
//            "  \u00C6 = AE " +       // Latin letter AE
//            "< \u00F8, \u00D8" +     // Latin letter o & O with stroke
//            "< \u00E5 = a\u030A," +  // Latin letter a with ring above
//            "  \u00C5 = A\u030A;" +  // Latin letter A with ring above
//            "  aa, AA"

    // Create a RuleBasedCollator using the defined rules
    override fun partTwo(input: List<Employee>): String = ""
}

fun main() {
    execute(Day12::class)
}
