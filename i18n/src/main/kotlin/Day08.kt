package advent.of.code

@Files("/Day08.txt")
class Day08 : Puzzle<List<String>, Int> {

    companion object {
        val vowels = listOf('a', 'e', 'i', 'o', 'u')
        val map = mapOf(
            'a' to "À, Á, Â, Ã, Ä, Å, à, á, â, ã, ä, å, Ā, ā, Ă, ă, Ą, ą",
            'c' to "Ç, ç, Ć, ć, Ĉ, ĉ, Ċ, ċ, Č, č",
            'd' to "Ď, ď",
            'e' to "È, É, Ê, Ë, è, é, ê, ë, Ē, ē, Ĕ, ĕ, Ė, ė, Ę, ę, Ě, ě",
            'g' to "Ĝ, ĝ, Ğ, ğ, Ġ, ġ, Ģ, ģ",
            'h' to "Ĥ, ĥ",
            'i' to "Ì, Í, Î, Ï, ì, í, î, ï, Ĩ, ĩ, Ī, ī, Ĭ, ĭ, Į, į, İ",
            'j' to "Ĵ, ĵ",
            'k' to "Ķ, ķ",
            'l' to "Ĺ, ĺ, Ļ, ļ, Ľ, ľ",
            'n' to "Ñ, ñ, Ń, ń, Ņ, ņ, Ň, ň",
            'o' to "Ò, Ó, Ô, Õ, Ö, ò, ó, ô, õ, ö, Ō, ō, Ŏ, ŏ, Ő, ő",
            'r' to "Ŕ, ŕ, Ŗ, ŗ, Ř, ř",
            's' to "Ś, ś, Ŝ, ŝ, Ş, ş, Š, š",
            't' to "Ţ, ţ, Ť, ť",
            'u' to "Ù, Ú, Û, Ü, ù, ú, û, ü, Ũ, ũ, Ū, ū, Ŭ, ŭ, Ů, ů, Ű, ű, Ų, ų",
            'w' to "Ŵ, ŵ",
            'y' to "Ý, ý, ÿ, Ŷ, ŷ, Ÿ",
            'z' to "Ź, ź, Ż, ż, Ž, ž"
        )
    }

    override fun parse(input: List<String>): List<String> = input

    override fun partOne(input: List<String>): Int {
        val unique = mutableMapOf<Char, Char>()
        map.entries.forEach { entry ->
            entry.value.split(',').forEach {
                unique[it.trim().first()] = entry.key
            }
        }

        val vowels = vowels.forEach { vowel ->  }

        return input.count { password ->
            if (password.length < 4) return@count false
            if (password.length > 12) return@count false
            if (password.none { it.isDigit() }) return@count false
            if (password.none { it.isUpperCase() }) return@count false
            if (password.none { it.isLowerCase() }) return@count false
            if (password.none { it.code > 127 }) return@count false

            true
        }
    }

    override fun partTwo(input: List<String>): Int = 0
}

fun main() {
    execute(Day08::class)
}
