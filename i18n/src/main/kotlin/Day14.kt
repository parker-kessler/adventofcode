package advent.of.code

import advent.of.code.Day14.JapaneseNumber.*

@Files("/Test.txt")
class Day14 : Puzzle<List<String>, Int> {

    data class Amount(val value: Long, val unit: JapaneseUnit)

    enum class JapaneseNumber(val char: Char, val value: Long) {
        ICHI('一', 1),
        NI('二', 2),
        SAN('三', 3),
        YON('四', 4),
        GO('五', 5),
        ROKU('六', 6),
        NANA('七', 7),
        HACHI('八', 8),
        KYU('九', 9),
        JU('十', 10),

        HYAKU('百', 100),
        SEN('千', 1_000),
        MAN('万', 10_000),

        ICHIOKU('億', 100_000_000);

        companion object {
            val byChar = entries.associateBy { it.char }
        }
    }

    enum class JapaneseUnit(val char: Char) {
        SHAKU('尺'),
        KEN('間'),
        JO('丈'),
        CHO('町'),
        RI('里'),

        MO('毛'),
        RIN('厘'),
        BU('分'),
        SUN('寸');

        companion object {
            val byChar = entries.associateBy { it.char }
        }
    }

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val equations = input.map { line ->
            val parts = line.split(" ")
            parseAmount(parts.first()) to parseAmount(parts.last())
        }
        println(equations.joinToString("\n"))
        return 0
    }

    private fun parseAmount(input: String) = Amount(
        value = parseJapaneseNumber(input),
        unit = JapaneseUnit.byChar[input.last()] ?: JapaneseUnit.SHAKU
    )

    private val powerOfTen = listOf(JU, HYAKU, SEN, MAN, ICHIOKU)

    private fun parseValue(input: List<JapaneseNumber>): Long {
        var sum = 0L
        var temp = 0L
        var multiplier = ICHI
        input.reversed().forEach { number ->
            when (number) {
                MAN, ICHIOKU -> {
                    sum += (temp * number.value)
                    temp = 0
                    multiplier = ICHI
                }
                JU, HYAKU, SEN -> {
                    multiplier = number
                }
                else -> temp += (multiplier.value * number.value)
            }
        }
        sum += temp
        return sum
    }

    fun parseJapaneseNumber(japaneseNumber: String): Long {
        val kanjiToValue = mapOf(
            "一" to 1, "二" to 2, "三" to 3, "四" to 4, "五" to 5,
            "六" to 6, "七" to 7, "八" to 8, "九" to 9, "十" to 10,
            "百" to 100, "千" to 1000, "万" to 10000, "億" to 100000000
        )

        var result = 0L
        var currentValue = 0L

        for (char in japaneseNumber) {
            val value = kanjiToValue[char.toString()] ?: continue
            if (value == 10 || value == 100 || value == 1000 || value == 10000 || value == 100000000) {
                currentValue = if (currentValue == 0L) 1L else currentValue
                currentValue *= value
                if (value == 10000 || value == 100000000) {
                    result += currentValue
                    currentValue = 0L
                }
            } else {
                currentValue += value
            }
        }
        return result + currentValue
    }


    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day14::class)
}
