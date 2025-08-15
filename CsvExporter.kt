package com.soumitro.smartrepair

import android.content.Context
import android.os.Environment
import java.io.File
import java.io.FileWriter

object CsvExporter {
    fun exportData(context: Context, data: List<Map<String, String>>, fileName: String): File {
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "$fileName.csv")
        val writer = FileWriter(file)

        if (data.isNotEmpty()) {
            val headers = data[0].keys
            writer.append(headers.joinToString(",")).append("\n")
            for (row in data) {
                writer.append(headers.joinToString(",") { row[it] ?: "" }).append("\n")
            }
        }

        writer.flush()
        writer.close()
        return file
    }
}