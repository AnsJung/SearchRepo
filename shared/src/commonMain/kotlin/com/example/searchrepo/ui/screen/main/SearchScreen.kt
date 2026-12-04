package com.example.searchrepo.ui.screen.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.*
import com.example.searchrepo.ui.components.SearchTextField
import com.example.searchrepo.ui.model.RepoUiModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SearchScreen(
    pagingData: Flow<PagingData<RepoUiModel>>,
    state: MainUiState,
    onSearchTextChanged: (String) -> Unit,
    header: @Composable () -> Unit,
    row: @Composable (RepoUiModel) -> Unit,
) {
    val presenter = remember(pagingData) {
        object : PagingDataPresenter<RepoUiModel>() {
            var rows by mutableStateOf(snapshot())
            override suspend fun presentPagingDataEvent(event: PagingDataEvent<RepoUiModel>) {
                rows = snapshot()
            }
        }
    }
    LaunchedEffect(presenter) { pagingData.collectLatest(presenter::collectFrom) }
    val loads by presenter.loadStateFlow.collectAsState()
    val rows = presenter.rows
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding().padding(top = 10.dp)) {
        header()
        SearchTextField(state.searchText, onSearchTextChanged)
        Spacer(Modifier.height(15.dp))
        Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceVariant)) {
            LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(top = 5.dp, bottom = 50.dp)) {
                items(rows.size, key = { rows[it]!!.id }) { index ->
                    presenter[index]?.let { row(it) }
                }
                if (loads?.append is LoadState.Loading) {
                    item { Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { CircularProgressIndicator() } }
                }
            }
            val error = (loads?.refresh as? LoadState.Error) ?: (loads?.append as? LoadState.Error)
            val message = when {
                error != null -> "에러 발생: ${error.error.message.orEmpty()}"
                !state.hasSearched -> "검색어를 입력해주세요"
                rows.isEmpty() && loads?.refresh is LoadState.NotLoading -> "검색 결과가 없습니다"
                else -> null
            }
            if (message != null) Text(message, Modifier.align(Alignment.TopCenter).padding(50.dp))
            if (loads?.refresh is LoadState.Loading) CircularProgressIndicator(Modifier.align(Alignment.Center))
        }
    }
}
