package com.openlingo.app.ui.screens

import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader

internal class BackupFileTooLargeException : IOException()

/** Reads at most the number of UTF-16 code units accepted by the existing importer. */
internal fun InputStream.readBackupText(maxChars: Int = 5_000_000): String {
    val reader = InputStreamReader(this, Charsets.UTF_8.newDecoder())
    val first = reader.read()
    val text = StringBuilder()
    if (first != -1 && first != 0xFEFF) text.append(first.toChar())
    val buffer = CharArray(8_192)
    while (true) {
        val count = reader.read(buffer)
        if (count == -1) break
        if (count > maxChars - text.length) throw BackupFileTooLargeException()
        text.append(buffer, 0, count)
    }
    if (text.length > maxChars) throw BackupFileTooLargeException()
    return text.toString()
}
