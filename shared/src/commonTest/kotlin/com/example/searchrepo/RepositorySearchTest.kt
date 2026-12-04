package com.example.searchrepo

import androidx.paging.PagingData
import com.example.searchrepo.data.model.RepoOriginModel
import com.example.searchrepo.data.repository.GithubRepository
import com.example.searchrepo.ui.screen.main.RepositorySearch
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class RepositorySearchTest {
    @Test
    fun searchesLatestTextAfterDebounceAndClearsBlankSearch() = runTest {
        val queries = mutableListOf<String>()
        val repository = object : GithubRepository {
            override fun getSearchRepoPaging(query: String) =
                flowOf(PagingData.empty<RepoOriginModel>()).also { queries.add(query) }
        }
        val search = RepositorySearch(repository, backgroundScope)
        search.onSearchTextChange("and")
        advanceTimeBy(300)
        search.onSearchTextChange("android")
        advanceTimeBy(499)
        assertTrue(queries.isEmpty())
        advanceTimeBy(1)
        runCurrent()
        assertEquals(listOf("android"), queries)
        assertTrue(search.uiState.value.hasSearched)
        search.onSearchTextChange("")
        runCurrent()
        assertFalse(search.uiState.value.hasSearched)
    }
}
