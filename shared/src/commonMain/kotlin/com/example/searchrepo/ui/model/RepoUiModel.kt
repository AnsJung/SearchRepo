package com.example.searchrepo.ui.model

import com.example.searchrepo.data.model.RepoOriginModel

data class RepoUiModel(
    val id: Int,
    val projectName: String,
    val description: String?,
    val language: String?,
    val stargazersCount: Int,
    val forksCount: Int,
    val userName: String,
    val avatarUrl: String,
    val updatedAt: String
)

fun RepoOriginModel.toMainModel(): RepoUiModel {
    return RepoUiModel(
        id = this.id,
        projectName = this.projectName,
        description = this.description,
        language = this.language,
        stargazersCount = this.stargazersCount,
        forksCount = this.forksCount,
        userName = this.userName,
        avatarUrl = this.avatarUrl,
        updatedAt = this.updatedAt
    )
}
