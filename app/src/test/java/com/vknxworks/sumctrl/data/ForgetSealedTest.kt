package com.vknxworks.sumctrl.data

import com.vknxworks.sumctrl.data.crypto.DataKeyStore
import com.vknxworks.sumctrl.data.crypto.KeyWrapper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.job
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.io.IOException
import java.nio.file.Files

/** What a reset leaves, and what an export of the history may call complete. */
class ForgetSealedTest {
    /** Stands in for the Android Keystore. */
    private class Hardware(val secret: Byte = 7, var busy: Boolean = false) : KeyWrapper {
        override fun isBusy(error: Throwable) = error is IOException
        override fun wrap(plain: ByteArray): ByteArray {
            if (busy) throw IOException("busy")
            return byteArrayOf(secret) + plain.reversedArray()
        }
        override fun unwrap(wrapped: ByteArray): ByteArray {
            if (busy) throw IOException("busy")
            check(wrapped[0] == secret) { "wrong key" }
            return wrapped.drop(1).reversed().toByteArray()
        }
    }

    private lateinit var dir: File
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Before fun setUp() { dir = Files.createTempDirectory("forget").toFile() }
    @After fun tearDown() {
        runBlocking { scope.coroutineContext.job.cancelAndJoin() }
        dir.deleteRecursively()
    }

    private fun names() = dir.list()!!.sorted()
    private suspend fun until(what: () -> Boolean) = withTimeout(10_000) { while (!what()) delay(5) }

    @Test fun nothingStaysAndWhatIsSavedInTheSameRunOpensAfterARestart() = runBlocking {
        val keys = DataKeyStore(dir, Hardware())
        val history = HistoryRepository(dir, scope, keys)
        val values = ValuesRepository(dir, scope, keys)
        history.add(listOf("1", "+", "1"), "2")
        values.put("rent", 7.toBigDecimal())
        until { names().containsAll(listOf("data.key", "data.key.2", "history.json", "values.json")) }
        assertTrue(forgetSealed(keys, history::clearNow, values::clearNow))
        assertEquals(emptyList<String>(), names())
        history.add(listOf("2", "+", "2"), "4")
        until { "history.json" in names() }
        val again = HistoryRepository(dir, scope, DataKeyStore(dir, Hardware()))
        assertEquals(listOf("4"), again.forExport()!!.sums.map { it.result })
    }

    @Test fun sumsThatComeInDuringAResetAreGoneOrOpenAfterARestart() = runBlocking {
        repeat(150) { round ->
            val d = File(dir, "r$round").apply { mkdirs() }
            val keys = DataKeyStore(d, Hardware())
            val history = HistoryRepository(d, scope, keys)
            history.add(listOf("1"), "1")
            // It waits for the first read, and can otherwise come in after the ones below.
            history.entries.first { it.isNotEmpty() }
            val adding = Thread { repeat(20) { n -> history.add(listOf("$n"), "$n"); Thread.yield() } }.apply { start() }
            assertTrue(forgetSealed(keys, history::clearNow))
            adding.join()
            history.add(listOf("9"), "999")
            until { File(d, "history.json").exists() }
            var found: List<String>? = null
            val open = withTimeoutOrNull(10_000) {
                while (true) {
                    found = HistoryRepository(d, scope, DataKeyStore(d, Hardware())).forExport()?.sums?.map { it.result }
                    if (found?.firstOrNull() == "999") break
                    delay(5)
                }
                true
            }
            assertTrue("round $round: $found", open == true)
        }
    }

    @Test fun aFileThatStaysKeepsTheKeyAndIsSaid() = runBlocking {
        val keys = DataKeyStore(dir, Hardware())
        assertTrue(keys.get(create = true) != null)
        assertFalse(forgetSealed(keys, { throw IOException("stays") }))
        assertEquals(listOf("data.key", "data.key.2"), names())
    }

    @Test fun anExportSaysWhatIsMissingAndIsNotMadeWhileTheHistoryIsShut() = runBlocking {
        val first = HistoryRepository(dir, scope, DataKeyStore(dir, Hardware()))
        first.add(listOf("1"), "1")
        until { "history.json" in names() }
        assertFalse(first.forExport()!!.missing)
        // Asked at once: the first read is waited for.
        assertEquals(1, HistoryRepository(dir, scope, DataKeyStore(dir, Hardware())).forExport()!!.sums.size)
        // Busy: none, also with a new sum in memory.
        val shut = HistoryRepository(dir, scope, DataKeyStore(dir, Hardware(busy = true)))
        assertNull(shut.forExport())
        shut.add(listOf("2"), "2")
        shut.entries.first { it.isNotEmpty() }
        assertNull(shut.forExport())
        // The key is lost and a new history has begun.
        val next = HistoryRepository(dir, scope, DataKeyStore(dir, Hardware(secret = 9)))
        next.add(listOf("3"), "3")
        until { names().any { it.startsWith("history.json.unreadable") } }
        until { runBlocking { next.forExport() } != null }
        val part = next.forExport()!!
        assertTrue(part.missing)
        assertEquals(listOf("3"), part.sums.map { it.result })
    }
}
