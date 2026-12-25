package com.vknxworks.sumctrl.data

import com.vknxworks.sumctrl.data.crypto.DataKeyStore
import com.vknxworks.sumctrl.data.crypto.Kept
import com.vknxworks.sumctrl.data.crypto.KeptFile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json
import java.io.File

/** How long a change that can't be saved is tried again: for a day, as long as the app runs. */
internal val KEEP_TRYING: List<Long> = listOf(300L, 1_000L, 4_000L, 15_000L, 60_000L) + List(288) { 300_000L }

/**
 * The calculator's history, kept in a JSON file in SumCtrl's private storage. Nothing leaves the phone;
 * Android's backups are switched off for the app.
 *
 * The file is encrypted at rest with the app's data key and never written unencrypted ([KeptFile]). The calculator
 * goes on without it ([Kept]): while the phone's secure storage is busy, new sums wait in memory; when the key is lost
 * a new history starts and the earlier one is kept aside. Its sums are put back if it ever opens again. Only "Clear
 * history" deletes it.
 */
class HistoryRepository(dir: File, private val scope: CoroutineScope, keys: DataKeyStore, onNotSaved: () -> Unit = {}) {
    private val _entries = MutableStateFlow<List<HistoryEntry>>(emptyList())

    /** Newest first. */
    val entries: StateFlow<List<HistoryEntry>> = _entries.asStateFlow()

    private val kept = Kept(file(dir, keys), emptyList(), keys, scope, onChange = { _entries.value = it }, goOn = true, onNotSaved = onNotSaved, retries = KEEP_TRYING)

    /** An earlier, encrypted history can't be opened and is kept (the History sheet says so). */
    val setAside: StateFlow<Boolean> = kept.aside

    init {
        kept.start()
    }

    /** What an export holds: [sums], and whether an earlier history that can't be opened is [missing] from them. */
    class Export(val sums: List<HistoryEntry>, val missing: Boolean)

    /** Waits until the history was read. Null when it can't be opened: an export would look like all of it. */
    suspend fun forExport(): Export? {
        kept.ready.first { it }
        return if (kept.unreadable.value) null else Export(_entries.value, kept.aside.value)
    }

    fun add(tokens: List<String>, result: String) = change { all ->
        // The same sum twice in a row is kept once.
        if (all.firstOrNull()?.let { it.tokens == tokens && it.result == result } == true) return@change all
        val now = System.currentTimeMillis()
        (listOf(HistoryEntry(now, now, tokens, result)) + all).take(MAX)
    }

    fun remove(id: Long) = change { all -> all.filterNot { it.id == id } }

    /** Sets or (with a blank [note]) removes the note on one sum. */
    fun setNote(id: Long, note: String) {
        val n = note.trim().take(NOTE_MAX).ifEmpty { null }
        change { all -> all.map { if (it.id == id) it.copy(note = n) else it } }
    }

    /** Deletes the history, and any earlier history that was kept aside because it couldn't be opened. */
    fun clear() {
        scope.launch { runCatching { kept.wipe() } }
    }

    /** For "Forgot PIN?": gone from the phone when this returns. Throws an IOException when something stayed. */
    suspend fun clearNow() = kept.wipe()

    /** In the order they were asked for, and shown at once. */
    private fun change(f: (List<HistoryEntry>) -> List<HistoryEntry>) {
        kept.post(f)
    }

    companion object {
        const val MAX = 500
        const val NOTE_MAX = 200
        private val json = Json { ignoreUnknownKeys = true }
        private val serializer = ListSerializer(HistoryEntry.serializer())

        internal fun file(dir: File, keys: DataKeyStore) = KeptFile(
            dir, "history.json", keys, emptyList(),
            decode = { json.decodeFromString(serializer, it) },
            encode = { json.encodeToString(serializer, it) },
            merge = { now, older -> (now + older).distinctBy { it.id }.sortedByDescending { it.time }.take(MAX) },
        )
    }
}
