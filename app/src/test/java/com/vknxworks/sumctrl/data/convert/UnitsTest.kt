package com.vknxworks.sumctrl.data.convert

import com.vknxworks.sumctrl.data.calc.Engine
import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

class UnitsTest {
    private fun conv(cat: String, value: String, from: String, to: String): String? {
        val c = Units.category(cat)
        return c.convert(BigDecimal(value), c.unit(from)!!, c.unit(to)!!)?.let { Engine.rounded(it).toPlainString() }
    }

    @Test
    fun torque() {
        assertEquals("73.7562149277", conv("torque", "100", "nm", "lbft"))
        assertEquals("98.0665", conv("torque", "10", "kgfm", "nm"))
        assertEquals("1", conv("torque", "12", "lbin", "lbft"))
    }

    @Test
    fun frequency() {
        assertEquals("100", conv("frequency", "6000", "rpm", "hz"))
        assertEquals("3000", conv("frequency", "50", "hz", "rpm"))
        assertEquals("2400", conv("frequency", "2.4", "ghz", "mhz"))
        assertEquals("6.28318530718", conv("frequency", "1", "hz", "rads"))
    }

    @Test
    fun defaultsAndOrder() {
        assertEquals("nm" to "lbft", Units.category("torque").let { it.defaultFrom to it.defaultTo })
        assertEquals("rpm" to "hz", Units.category("frequency").let { it.defaultFrom to it.defaultTo })
        assertEquals(listOf("angle", "torque", "frequency"), Units.all.takeLast(3).map { it.id })
        // Every category's defaults exist, and ids are unique within a category.
        Units.all.forEach { c ->
            assertEquals(c.id, c.units.size, c.units.map { it.id }.toSet().size)
            assert(c.unit(c.defaultFrom) != null && c.unit(c.defaultTo) != null) { c.id }
        }
    }
}
