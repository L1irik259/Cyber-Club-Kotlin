package org.example

import org.example.cli.JsonFileSaver
import org.example.infrastructure.client.ExternalApiClient
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class Application {

    @Bean
    fun fetchAndSaveHostsGroupedJson(
        externalApiClient: ExternalApiClient
    ) = CommandLineRunner {
        val outputFilePath = "hosts-grouped.json"
        val json = externalApiClient.fetchRawJson()

        JsonFileSaver().save(json, outputFilePath)
        println("JSON saved to $outputFilePath")
    }
}

fun main(args: Array<String>) {
    runApplication<Application>(*args)
}