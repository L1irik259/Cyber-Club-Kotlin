package org.example.cli

import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path

class JsonFileSaver {

    fun save(json: String, outputFilePath: String) {
        val path = Path.of(outputFilePath)
        path.parent?.let { Files.createDirectories(it) }
        Files.writeString(path, json, StandardCharsets.UTF_8)
    }
}
