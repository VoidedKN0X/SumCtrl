package com.vknxworks.sumctrl.data.calc

import android.view.KeyEvent

/** What a key of a hardware keyboard does on the calculator page. */
sealed interface HardwareKey {
    /** A key of the keypad: digits, operators, brackets, backspace. */
    class Edit(val change: (CalcState) -> CalcState) : HardwareKey
    data object Equals : HardwareKey
    data object ClearAll : HardwareKey
}

/**
 * A Bluetooth or USB keyboard types on the calculator, the same keys as the Linux app: digits, the decimal
 * point or comma, + - * x / ^ % ! ( ), = or Enter for the result, Backspace, and Delete for AC.
 */
object HardwareKeys {
    /**
     * [char] is the character the key types with the modifiers held (0 for none), [keyCode] Android's key
     * code. Keys held with Ctrl, Alt or Meta are left to the system. Null: not a calculator key.
     */
    fun action(char: Int, keyCode: Int, withModifier: Boolean): HardwareKey? {
        if (withModifier) return null
        when (keyCode) {
            KeyEvent.KEYCODE_DEL -> return HardwareKey.Edit { it.backspace() }
            KeyEvent.KEYCODE_FORWARD_DEL -> return HardwareKey.ClearAll
            KeyEvent.KEYCODE_ENTER, KeyEvent.KEYCODE_NUMPAD_ENTER, KeyEvent.KEYCODE_NUMPAD_EQUALS -> return HardwareKey.Equals
        }
        return when (val c = char.toChar()) {
            in '0'..'9' -> HardwareKey.Edit { it.digit(c.toString()) }
            '.', ',' -> HardwareKey.Edit { it.point() }
            '+' -> HardwareKey.Edit { it.operator(Engine.PLUS) }
            '-' -> HardwareKey.Edit { it.operator(Engine.MINUS) }
            '*', 'x' -> HardwareKey.Edit { it.operator(Engine.TIMES) }
            '/' -> HardwareKey.Edit { it.operator(Engine.DIVIDE) }
            '^' -> HardwareKey.Edit { it.operator(Engine.POWER) }
            '%' -> HardwareKey.Edit { it.postfix(Engine.PERCENT) }
            '!' -> HardwareKey.Edit { it.postfix(Engine.FACTORIAL) }
            '(' -> HardwareKey.Edit { it.open() }
            ')' -> HardwareKey.Edit { it.close() }
            '=' -> HardwareKey.Equals
            else -> null
        }
    }
}
