package org.example.infrastructure

import org.example.infrastructure.client.ExternalApiClient
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/external")
class ExternalApiController(
    private val externalApiClient: ExternalApiClient
) {

    @GetMapping("/hosts/grouped", produces = [MediaType.APPLICATION_JSON_VALUE])
    fun getHostsGroupedJson(): ResponseEntity<String> {
        val json = externalApiClient.fetchRawJson()
        return ResponseEntity.ok(json)
    }
}