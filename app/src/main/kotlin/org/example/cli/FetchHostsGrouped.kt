package org.example.cli

import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

private const val URL = "https://api.ggbook.ru/extended/hosts/grouped"
private const val DEFAULT_USER_AUTHORIZATION =
    "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VySWQiOjExNDg0LCJ1c2VybmFtZSI6ImtpcmlsbDI1OSIsImNsdWJJZCI6Im9leHR0cWk0Nmp5ZjEwdCIsImRvbWFpbiI6IjFsMGhyZWp3eW1rNTEweSIsImlhdCI6MTc3MjE5NTgwNiwiZXhwIjoxNzc0Nzg3ODA2fQ.L1OtJPSAjm5CjKljCPITduUsMcTiov_UfcmOIXPSNNA"
private const val DEFAULT_OUTPUT_FILE = "hosts-grouped.json"
private val jsonFileSaver = JsonFileSaver()

fun main(args: Array<String>) {
    val token = System.getenv("GGBOOK_USERAUTHORIZATION")?.takeIf { it.isNotBlank() }
        ?: DEFAULT_USER_AUTHORIZATION
    val outputFilePath = args.firstOrNull()?.takeIf { it.isNotBlank() }
        ?: System.getenv("GGBOOK_OUTPUT_FILE")?.takeIf { it.isNotBlank() }
        ?: DEFAULT_OUTPUT_FILE

    val request = HttpRequest.newBuilder()
        .uri(URI.create(URL))
        .header("userauthorization", token)
        .GET()
        .build()

    val response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString())

    if (response.statusCode() in 200..299) {
        jsonFileSaver.save(response.body(), outputFilePath)
        print(response.body())
        return
    }

    System.err.println("Request failed with status ${response.statusCode()}")
    System.err.print(response.body())
}
