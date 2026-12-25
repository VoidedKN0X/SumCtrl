package com.vknxworks.sumctrl.data

import com.vknxworks.sumctrl.data.crypto.DataKeyStore
import com.vknxworks.sumctrl.data.crypto.KeyWrapper
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/** An earlier history and earlier values that open again join the newer ones. */
class KeptValuesTest {
    @get:Rule val folder = TemporaryFolder()

    private val keys by lazy {
        DataKeyStore(folder.root, object : KeyWrapper {
            override fun wrap(plain: ByteArray) = plain.reversedArray()
            override fun unwrap(wrapped: ByteArray) = wrapped.reversedArray()
        })
    }

    private fun aside(name: String) = File(folder.root, name).renameTo(File(folder.root, "$name.unreadable"))

    @Test fun history() {
        fun sum(t: Long) = HistoryEntry(t, t, listOf("$t"), "$t")
        HistoryRepository.file(folder.root, keys).save(listOf(sum(3), sum(1)))
        aside("history.json")
        HistoryRepository.file(folder.root, keys).save(listOf(sum(4), sum(3), sum(2)))
        assertEquals(listOf(4L, 3L, 2L, 1L), HistoryRepository.file(folder.root, keys).load()!!.map { it.id })
    }

    @Test fun values() {
        ValuesRepository.file(folder.root, keys).save(StoredValues("7", listOf(NamedValue("rent", "1"), NamedValue("Tax", "2"))))
        aside("values.json")
        ValuesRepository.file(folder.root, keys).save(StoredValues(null, listOf(NamedValue("tax", "3"))))
        assertEquals(StoredValues("7", listOf(NamedValue("rent", "1"), NamedValue("tax", "3"))), ValuesRepository.file(folder.root, keys).load())
    }
}
