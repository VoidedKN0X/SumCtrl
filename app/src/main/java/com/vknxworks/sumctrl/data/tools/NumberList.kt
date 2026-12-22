package com.vknxworks.sumctrl.data.tools

import com.vknxworks.sumctrl.data.NumFmt
import java.math.BigDecimal
import java.math.MathContext

/** A typed or pasted list of numbers and its statistics. Pure Kotlin, no Android. */
object NumberList {
    /** Longest text that is looked at. */
    const val MAX_LENGTH = 20_000

    /** [skipped]: how many pieces weren't a number (words, headings). */
    data class Parsed(val numbers: List<BigDecimal>, val skipped: Int)

    private val MC = MathContext.DECIMAL128
    private val SEPARATORS = Regex("[\\s;|]+")
    private val GROUPED = Regex("-?[0-9]{1,3}(,[0-9]{3})+|-?[0-9]{1,3}(\\.[0-9]{3})+")
    private const val AROUND = "€$£¥%()[]\"':"

    /**
     * Numbers separated by spaces, new lines, tabs or semicolons. A comma right after a number ("12, 15") separates
     * too; inside a number a comma or a point is the decimal separator, as in every other field. "1,2,3" is three
     * numbers, "1,000,000" is one.
     */
    fun parse(text: String): Parsed {
        val out = ArrayList<BigDecimal>()
        var skipped = 0
        // A no-break space groups thousands ("1\u202F234"): it belongs to the number.
        val t = text.take(MAX_LENGTH).replace("\u202F", "").replace("\u00A0", "").replace('\u2212', '-')
        for (raw in t.split(SEPARATORS)) {
            val piece = raw.trim { it in AROUND || it == ',' }.trimEnd('.')
            if (piece.isEmpty()) continue
            for (p in split(piece)) {
                val v = number(p)
                if (v != null) out += v else skipped++
            }
        }
        return Parsed(out, skipped)
    }

    private fun split(piece: String): List<String> =
        if (piece.count { it == ',' } > 1 && '.' !in piece && !GROUPED.matches(piece)) piece.split(',').filter { it.isNotEmpty() } else listOf(piece)

    private fun number(p: String): BigDecimal? {
        // Digits and separators only: "1e999999999" must not become a number that takes minutes to add up.
        if (p.length > 40 || p.none { it.isDigit() } || !p.removePrefix("-").removePrefix("+").all { it in '0'..'9' || it == ',' || it == '.' }) return null
        val signless = p.removePrefix("+")
        if (GROUPED.matches(signless) && signless.count { it == ',' || it == '.' } > 1) return signless.replace(",", "").replace(".", "").toBigDecimalOrNull()
        return NumFmt.parse(signless)
    }

    data class Stats(
        val count: Int,
        val sum: BigDecimal,
        val mean: BigDecimal,
        val median: BigDecimal,
        val lowest: BigDecimal,
        val highest: BigDecimal,
        /** Of a sample (divided by n - 1); null for a single number. */
        val deviationSample: BigDecimal?,
        /** Of the whole population (divided by n). */
        val deviationAll: BigDecimal,
    )

    /** Null for an empty list. */
    fun stats(numbers: List<BigDecimal>): Stats? {
        if (numbers.isEmpty()) return null
        val n = numbers.size
        val sum = numbers.fold(BigDecimal.ZERO) { a, b -> a.add(b) }
        val mean = sum.divide(BigDecimal(n), MC)
        val sorted = numbers.sorted()
        val median = if (n % 2 == 1) sorted[n / 2] else sorted[n / 2 - 1].add(sorted[n / 2]).divide(BigDecimal(2), MC)
        val squares = numbers.fold(BigDecimal.ZERO) { a, b -> a.add(b.subtract(mean, MC).pow(2, MC), MC) }
        return Stats(
            n, sum, mean, median, sorted.first(), sorted.last(),
            deviationSample = if (n > 1) squares.divide(BigDecimal(n - 1), MC).sqrt(MC) else null,
            deviationAll = squares.divide(BigDecimal(n), MC).sqrt(MC),
        )
    }
}
