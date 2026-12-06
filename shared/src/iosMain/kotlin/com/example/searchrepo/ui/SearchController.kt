package com.example.searchrepo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.ComposeUIViewController
import androidx.compose.ui.unit.dp
import com.example.searchrepo.ui.components.RepositoryCard
import com.example.searchrepo.data.api.createGithubApi
import com.example.searchrepo.data.repository.GithubRepositoryImpl
import com.example.searchrepo.ui.screen.main.RepositorySearch
import com.example.searchrepo.ui.screen.main.SearchScreen
import platform.UIKit.UIViewController

@OptIn(ExperimentalComposeApi::class)
fun searchController(): UIViewController = ComposeUIViewController(configure = {
    accessibilitySyncOptions = androidx.compose.ui.platform.AccessibilitySyncOptions.Always(null)
}) {
    val scope = rememberCoroutineScope()
    val search = remember { RepositorySearch(GithubRepositoryImpl(createGithubApi("https://api.github.com")), scope) }
    val state by search.uiState.collectAsState()
    MaterialTheme {
        SearchScreen(search.pagingData, state, search::onSearchTextChange, header = {
            Text("GitHub 레포지토리 검색", Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
        }, row = { repo ->
            RepositoryCard(repo) {
                Text(listOfNotNull(repo.language, "★ ${repo.stargazersCount}", "Forks ${repo.forksCount}").joinToString(" · "))
            }
        })
    }
}
