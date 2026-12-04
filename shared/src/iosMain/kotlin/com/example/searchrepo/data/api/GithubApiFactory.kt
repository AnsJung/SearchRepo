package com.example.searchrepo.data.api

import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin

fun createGithubApi(baseUrl: String): GithubAPI {
    return KtorGithubAPI(HttpClient(Darwin), baseUrl)
}
