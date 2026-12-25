package com.vknxworks.sumctrl.data

import com.vknxworks.sumctrl.data.calc.Engine
import com.vknxworks.sumctrl.data.crypto.DataKeyStore
import com.vknxworks.sumctrl.data.crypto.Kept
import com.vknxworks.sumctrl.data.crypto.KeptFile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.math.BigDecimal

/** A number saved under a name, to use in sums by name. [value] is the exact plain decimal string. */
@Serializable
data class NamedValue(val name: String, val value: String)

/** The memory (null when empty) and the named values, as stored. */
@Serializable
data class StoredValues(val memory: String? = null, val values: List<NamedValue> = emptyList())

/**
 * The calculator's memory (M+, M−, MR, MC) and named values, kept in `values.json` in SumCtrl's private
 * storage and encrypted at rest with the same data key as the history, with the same rules ([HistoryRepository]).
 * Values here win on a name clash when an earlier file that couldn't be opened is put back. Only [clear] deletes it.
 */
class ValuesRepository(dir: File, private val scope: CoroutineScope, keys: DataKeyStore, onNotSaved: () -> Unit = {}) {
    private val _state = MutableStateFlow(StoredValues())
    val state: StateFlow<StoredValues> = _state.asStateFlow()

    private val kept = Kept(file(dir, keys), StoredValues(), keys, scope, onChange = { _state.value = it }, goOn = true, onNotSaved = onNotSaved, retries = KEEP_TRYING)

    /** Earlier values that are stored encrypted can't be opened, and are kept. */
    val setAside: StateFlow<Boolean> = kept.aside

    init {
        kept.start()
    }

    /** The memory and every named value, keyed the way [Engine.evaluate] looks them up. */
    fun lookup(s: StoredValues = _state.value): Map<String, BigDecimal> {
        val m = HashMap<String, BigDecimal>()
        s.values.forEach { v -> v.value.toBigDecimalOrNull()?.let { m[v.name] = it } }
        s.memory?.toBigDecimalOrNull()?.let { m[Engine.MEMORY] = it }
        return m
    }

    val memory: BigDecimal? get() = _state.value.memory?.toBigDecimalOrNull()

    /** M+ (or M− with a negative [v]): adds to the memory. */
    fun addToMemory(v: BigDecimal) = change { all ->
        val now = all.memory?.toBigDecimalOrNull() ?: BigDecimal.ZERO
        all.copy(memory = now.add(v, java.math.MathContext.DECIMAL128).toPlainString())
    }

    /** MC. */
    fun clearMemory() = change { it.copy(memory = null) }

    /** Saves [v] under [name], replacing a value of the same name (names are compared without case). */
    fun put(name: String, v: BigDecimal) = change { all ->
        val rest = all.values.filterNot { it.name.equals(name, ignoreCase = true) }
        all.copy(values = (rest + NamedValue(name, v.toPlainString())).sortedBy { it.name.lowercase() })
    }

    fun remove(name: String) = change { all -> all.copy(values = all.values.filterNot { it.name == name }) }

    /** Deletes the memory, every named value and any earlier values kept aside. */
    fun clear() {
        scope.launch { runCatching { kept.wipe() } }
    }

    /** For "Forgot PIN?": gone from the phone when this returns. Throws an IOException when something stayed. */
    suspend fun clearNow() = kept.wipe()

    /** In the order they were asked for, and shown at once. */
    private fun change(f: (StoredValues) -> StoredValues) {
        kept.post(f)
    }

    companion object {
        private val json = Json { ignoreUnknownKeys = true }

        internal fun file(dir: File, keys: DataKeyStore) = KeptFile(
            dir, "values.json", keys, StoredValues(),
            decode = { json.decodeFromString(StoredValues.serializer(), it) },
            encode = { json.encodeToString(StoredValues.serializer(), it) },
            merge = { now, older ->
                val names = now.values.map { it.name.lowercase() }.toSet()
                StoredValues(
                    memory = now.memory ?: older.memory,
                    values = (now.values + older.values.filter { it.name.lowercase() !in names }).sortedBy { it.name.lowercase() },
                )
            },
        )

        const val NAME_MAX = 16

        private val RESERVED = setOf("e", "m", "ans", "pi", "π", "sin", "cos", "tan", "asin", "acos", "atan", "ln", "log", "mod")

        /** A name a value can have: a letter, then letters, digits or "_", at most [NAME_MAX], not a key's name. */
        fun validName(name: String): Boolean =
            name.length in 1..NAME_MAX &&
                name[0].isLetter() &&
                name.all { it.isLetterOrDigit() || it == '_' } &&
                name.lowercase() !in RESERVED
    }
}
