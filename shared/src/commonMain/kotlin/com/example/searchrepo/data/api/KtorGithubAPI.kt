package com.example.searchrepo.data.api

import com.example.searchrepo.data.model.ResponseRepos
import io.ktor.client.HttpClient
import io.ktor.client.plugins.expectSuccess
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import kotlinx.serialization.json.Json

internal class KtorGithubAPI(
    private val client: HttpClient,
    baseUrl: String,
) : GithubAPI {
    private val searchUrl = "${baseUrl.trimEnd('/')}/search/repositories"
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun searchRepos(query: String, page: Int, perPage: Int): ResponseRepos {
        val response = client.get(searchUrl) {
            expectSuccess = true
            header(HttpHeaders.Accept, "application/vnd.github+json")
            header(HttpHeaders.UserAgent, "SearchRepo")
            parameter("q", query)
            parameter("page", page)
            parameter("per_page", perPage)
        }
        return json.decodeFromString<ResponseRepos>(response.bodyAsText())
    }
}
