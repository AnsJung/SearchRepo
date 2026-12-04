package com.example.searchrepo.data.api

import com.example.searchrepo.data.model.ResponseRepos

interface GithubAPI {

    suspend fun searchRepos(
        query: String,
        page: Int, // 페이지 번호
        perPage: Int // 한 페이지당 개수
    ): ResponseRepos
}
