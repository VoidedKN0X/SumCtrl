package com.vknxworks.sumctrl.data

import com.vknxworks.sumctrl.data.calc.Engine
import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

/** A long whole number is shown as it is, not with zeros in place of its last digits. */
class LongNumbersTest {
    private val fmt = NumFmt('.', ' ', "EUR")
    private fun result(s: String) = fmt.result(BigDecimal(s))
    private fun number(s: String) = fmt.number(BigDecimal(s))

    @Test
    fun `a whole result keeps all its digits`() {
        assertEquals("121 932 591 483 006", result("121932591483006"))
        assertEquals("−121 932 591 483 006", result("-121932591483006"))
        assertEquals("1 000 000 000 001", result("1000000000001"))
        assertEquals("999 999 999 999 999", result("999999999999999"))
        assertEquals("1 234 567 890 123", result("1234567890123.45"))
        assertEquals("123 456 789 012", number("123456789012"))
        assertEquals("12 345 678 901", number("12345678901.23"))
    }

    @Test
    fun `everything else stays as it was`() {
        assertEquals("123 456 789 012", result("123456789012"))
        assertEquals("123 456.789012", result("123456.7890123"))
        assertEquals("0.333333333333", result("0.3333333333333333333"))
        assertEquals("100 000 000 000 000", result("99999999999999.98"))
        assertEquals("1E15", result("999999999999999.7"))
        assertEquals("1.234567891E15", result("1234567890987654"))
        assertEquals("1.5E20", result("150000000000000000000"))
        assertEquals("1 234 567 890", number("1234567890.12"))
        assertEquals("0.3333333333", number("0.3333333333333333333"))
        assertEquals("0", result("0"))
    }

    @Test
    fun `going on from a long result starts from the same number`() {
        assertEquals("121932591483006", Engine.tokensOf(BigDecimal("121932591483006")).joinToString(""))
    }
}
