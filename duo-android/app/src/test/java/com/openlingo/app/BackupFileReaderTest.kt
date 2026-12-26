package com.openlingo.app

import com.openlingo.app.ui.screens.BackupFileTooLargeException
import com.openlingo.app.ui.screens.readBackupText
import java.nio.charset.CharacterCodingException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class BackupFileReaderTest {
    @Test fun readsUtf8WithoutCountingAnOptionalBom() {
        val json = """{"name":"Álvaro・練習"}"""
        assertEquals(json, "\uFEFF$json".byteInputStream().use { it.readBackupText(json.length) })
        assertEquals(json, json.byteInputStream().use { it.readBackupText(json.length) })
    }

    @Test fun rejectsFilesBeyondTheImporterLimit() {
        assertThrows(BackupFileTooLargeException::class.java) { "abcd".byteInputStream().use { it.readBackupText(3) } }
    }

    @Test fun reportsInvalidUtf8InsteadOfSilentlyChangingIt() {
        assertThrows(CharacterCodingException::class.java) { byteArrayOf(0xC3.toByte()).inputStream().use { it.readBackupText() } }
    }
}
