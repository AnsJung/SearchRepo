package com.example.searchrepo.data.api

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import okhttp3.OkHttpClient

fun createGithubApi(baseUrl: String, okHttpClient: OkHttpClient): GithubAPI {
    val client = HttpClient(OkHttp) {
        engine {
            preconfigured = okHttpClient
        }
    }
    return KtorGithubAPI(client, baseUrl)
}
