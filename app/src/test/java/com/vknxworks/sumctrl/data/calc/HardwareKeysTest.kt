package com.vknxworks.sumctrl.data.calc

import android.view.KeyEvent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

class HardwareKeysTest {
    /** Types [keys] as a keyboard would; "\n" is Enter, "\b" Backspace. Returns the state and the last result. */
    private fun type(keys: String): Pair<CalcState, BigDecimal?> {
        var s = CalcState()
        var result: BigDecimal? = null
        for (ch in keys) {
            val code = when (ch) {
                '\n' -> KeyEvent.KEYCODE_ENTER
                '\b' -> KeyEvent.KEYCODE_DEL
                else -> KeyEvent.KEYCODE_UNKNOWN
            }
            when (val k = HardwareKeys.action(if (ch == '\n' || ch == '\b') 0 else ch.code, code, false)) {
                is HardwareKey.Edit -> s = s.edit(k.change)
                HardwareKey.Equals -> s.equals(true).let { s = it.first; result = it.second }
                HardwareKey.ClearAll -> s = s.clear()
                null -> error("not a key: $ch")
            }
        }
        return s to result
    }

    @Test
    fun typesASum() {
        assertEquals(0, BigDecimal(15).compareTo(type("12+3\n").second))
        assertEquals(0, BigDecimal(14).compareTo(type("2*(3+4)=").second))
        assertEquals(0, BigDecimal("2.5").compareTo(type("5/2\n").second))
        assertEquals(0, BigDecimal("2.5").compareTo(type("5/2,0\n").second))
        assertEquals(0, BigDecimal(8).compareTo(type("2^3\n").second))
        assertEquals(0, BigDecimal(6).compareTo(type("2x3\n").second))
        assertEquals(0, BigDecimal(24).compareTo(type("4!\n").second))
    }

    @Test
    fun backspaceAndDelete() {
        assertEquals(listOf("1", "2"), type("123\b").first.tokens)
        assertTrue(HardwareKeys.action(0, KeyEvent.KEYCODE_FORWARD_DEL, false) is HardwareKey.ClearAll)
        assertTrue(HardwareKeys.action(0, KeyEvent.KEYCODE_NUMPAD_ENTER, false) is HardwareKey.Equals)
    }

    @Test
    fun otherKeysAreLeftAlone() {
        assertNull(HardwareKeys.action('a'.code, KeyEvent.KEYCODE_A, false))
        assertNull(HardwareKeys.action(0, KeyEvent.KEYCODE_TAB, false))
        assertNull(HardwareKeys.action(0, KeyEvent.KEYCODE_BACK, false))
        // Ctrl+C and the like belong to the system.
        assertNull(HardwareKeys.action('1'.code, KeyEvent.KEYCODE_1, true))
    }
}
