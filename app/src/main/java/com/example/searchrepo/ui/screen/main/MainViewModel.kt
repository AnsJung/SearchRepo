package com.example.searchrepo.ui.screen.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.searchrepo.data.local.PreferenceRepository
import com.example.searchrepo.data.repository.GithubRepository
import com.example.searchrepo.ui.model.toDetailModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    githubRepository: GithubRepository,
    private val preferenceRepository: PreferenceRepository
) : ViewModel() {
    private val search = RepositorySearch(githubRepository, viewModelScope)
    val uiState = search.uiState
    val pagingData = search.pagingData
    val isDarkMode: StateFlow<Boolean> = preferenceRepository.isDarkMode
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    fun onSearchTextChange(text: String) = search.onSearchTextChange(text)
    fun refreshSearched() = search.refreshSearched()
    fun onDialogDismiss() = search.onDialogDismiss()
    fun getDetailItem(id: Int) = search.getItem(id)?.toDetailModel()

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            preferenceRepository.setDarkMode(enabled)
        }
    }

}
