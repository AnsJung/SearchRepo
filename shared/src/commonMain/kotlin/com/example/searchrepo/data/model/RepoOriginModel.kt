package com.example.searchrepo.data.model

import kotlinx.serialization.Serializable

@Serializable
data class RepoOriginModel(
    val id: Int,
    val projectName: String,
    val description: String?,
    val htmlUrl: String,
    val language: String?,
    val stargazersCount: Int,
    val forksCount: Int,
    val userName: String,
    val avatarUrl: String,
    val updatedAt: String,
    val topics: List<String>,
    val watchersCount: Int,
    val openIssuesCount: Int,
    val licenseName: String?,
    val defaultBranch: String,
    val createdAt: String,
)
