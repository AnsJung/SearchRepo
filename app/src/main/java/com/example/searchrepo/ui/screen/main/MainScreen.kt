package com.example.searchrepo.ui.screen.main

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.searchrepo.R
import com.example.searchrepo.ui.components.AppTopBar
import com.example.searchrepo.ui.components.CustomDialog
import com.example.searchrepo.ui.components.RepoItem
import com.example.searchrepo.ui.screen.detail.DetailRepoModel

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onNavigateToDetail: (DetailRepoModel) -> Unit,
    isDarkMode: Boolean,
    onChangeTheme: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val detailNotFoundMessage = stringResource(R.string.error_detail_not_found)
    SearchScreen(
        pagingData = viewModel.pagingData,
        state = state,
        header = { AndroidSearchHeader(isDarkMode, viewModel::refreshSearched, onChangeTheme) },
        onSearchTextChanged = viewModel::onSearchTextChange,
        row = { repo ->
            RepoItem(repo, Modifier.clickable {
                val detail = viewModel.getDetailItem(repo.id)
                if (detail != null) {
                    onNavigateToDetail(detail)
                } else {
                    Toast.makeText(context, detailNotFoundMessage, Toast.LENGTH_SHORT).show()
                }
            })
        }
    )
    if (state.showGuideDialog) {
        CustomDialog(
            onDismissRequest = {
                viewModel.onDialogDismiss()
            },
            onConfirm = {
                viewModel.onDialogDismiss()
            },
            confirmBtnColor = MaterialTheme.colorScheme.primary,
            title = stringResource(R.string.dialog_title_notice),
            message = stringResource(R.string.search_clear_guide_message)
        )
    }
}

@Composable
private fun AndroidSearchHeader(isDarkMode: Boolean, onRefreshSearched: () -> Unit, onChangeTheme: () -> Unit) {
    val themeIcon = if (isDarkMode) R.drawable.ic_set_light else R.drawable.ic_set_dark
    val themeContentDescription = if (isDarkMode) {
        stringResource(R.string.cd_switch_to_light_mode)
    } else {
        stringResource(R.string.cd_switch_to_dark_mode)
    }
    AppTopBar(
        title = stringResource(R.string.main_title),
        actions = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onRefreshSearched() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_refresh),
                    contentDescription = stringResource(R.string.cd_refresh),
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onChangeTheme() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(themeIcon),
                    contentDescription = themeContentDescription,
                    modifier = Modifier.size(20.dp),
                    tint = if (isDarkMode) Color(0xffFBBF24) else Color.Unspecified
                )
            }
        }
    )
}
