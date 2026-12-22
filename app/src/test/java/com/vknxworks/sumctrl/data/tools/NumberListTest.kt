package com.vknxworks.sumctrl.data.tools

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

class NumberListTest {
    private fun list(t: String) = NumberList.parse(t).numbers.map { it.toPlainString() }

    @Test fun separators() {
        assertEquals(listOf("12", "15", "18.5"), list("12, 15, 18,5"))
        assertEquals(listOf("1", "2", "3"), list("1\n2\r\n3\n"))
        assertEquals(listOf("1", "2", "3"), list("1,2,3"))
        assertEquals(listOf("1.5", "-2.25"), list("1,5;-2.25"))
        assertEquals(listOf("7", "8"), list("7\t8"))
    }

    @Test fun groups() {
        assertEquals(listOf("1000000", "1234.5"), list("1,000,000 1.234,5"))
        assertEquals(listOf("1234.5"), list("1\u202F234,5"))
        assertEquals(listOf("12.50", "3"), list("\u20AC 12.50 \u20AC3"))
    }

    @Test fun wordsAreCounted() {
        val p = NumberList.parse("Total 12 kg 1e999999999")
        assertEquals(listOf(BigDecimal(12)), p.numbers)
        assertEquals(3, p.skipped)
        assertTrue(NumberList.parse("").numbers.isEmpty())
    }

    @Test fun statistics() {
        val s = NumberList.stats(NumberList.parse("2 4 4 4 5 5 7 9").numbers)!!
        assertEquals(8, s.count)
        assertEquals(0, s.sum.compareTo(BigDecimal(40)))
        assertEquals(0, s.mean.compareTo(BigDecimal(5)))
        assertEquals(0, s.median.compareTo(BigDecimal("4.5")))
        assertEquals(0, s.deviationAll.compareTo(BigDecimal(2)))
        assertEquals("2.1380899352", s.deviationSample!!.toPlainString().take(12))
        assertEquals(0, s.lowest.compareTo(BigDecimal(2)))
        assertEquals(0, s.highest.compareTo(BigDecimal(9)))
    }

    @Test fun oneAndNone() {
        assertNull(NumberList.stats(emptyList()))
        val s = NumberList.stats(listOf(BigDecimal("3.5")))!!
        assertNull(s.deviationSample)
        assertEquals(0, s.deviationAll.signum())
        assertEquals(0, s.median.compareTo(BigDecimal("3.5")))
    }
}
