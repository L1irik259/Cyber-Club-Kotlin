package org.example.infrastructure.client

import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient

@Component
class ExternalApiClient(
    private val webClient: WebClient
) {

    private val userAuthorizationToken =
        "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VySWQiOjExNDg0LCJ1c2VybmFtZSI6ImtpcmlsbDI1OSIsImNsdWJJZCI6Im9leHR0cWk0Nmp5ZjEwdCIsImRvbWFpbiI6IjFsMGhyZWp3eW1rNTEweSIsImlhdCI6MTc3MjE5NTgwNiwiZXhwIjoxNzc0Nzg3ODA2fQ.L1OtJPSAjm5CjKljCPITduUsMcTiov_UfcmOIXPSNNA"

    fun fetchRawJson(): String {
        return webClient.get()
            .uri("/hosts/grouped")
            .header("userauthorization", userAuthorizationToken)
            .retrieve()
            .bodyToMono(String::class.java)
            .block() ?: throw RuntimeException("Empty response")
    }
}