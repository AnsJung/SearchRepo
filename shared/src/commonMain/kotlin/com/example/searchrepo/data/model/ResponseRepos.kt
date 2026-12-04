package com.example.searchrepo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResponseRepos(
    @SerialName("total_count")
    val totalCount: Int,
    @SerialName("incomplete_results")
    val incompleteResults: Boolean,
    val items: List<Repo>
)

@Serializable
data class Repo(
    val id: Int,
    val name: String,
    val description: String? = null,
    @SerialName("html_url")
    val htmlUrl: String,
    val language: String? = null,
    @SerialName("stargazers_count")
    val stargazersCount: Int,
    @SerialName("forks_count")
    val forksCount: Int,
    @SerialName("owner")
    val owner: Owner,
    @SerialName("updated_at")
    val updatedAt: String,
    val topics: List<String> = emptyList(),
    @SerialName("watchers_count")
    val watchersCount: Int,
    @SerialName("open_issues")
    val openIssuesCount: Int,
    val license: License? = null,
    @SerialName("default_branch")
    val defaultBranch: String,
    @SerialName("created_at")
    val createdAt: String
)

@Serializable
data class License(
    val name: String? = null,
)

@Serializable
data class Owner(
    val login: String,
    @SerialName("avatar_url")
    val avatarUrl: String
)
