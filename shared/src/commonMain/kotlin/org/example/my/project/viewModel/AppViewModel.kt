package org.example.my.project.viewModel

import dev.icerock.moko.mvvm.flow.cStateFlow
import dev.icerock.moko.mvvm.viewmodel.ViewModel
import io.ktor.utils.io.printStack
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.my.project.model.Anime
import org.example.my.project.usecase.GetTopAnimeUseCase
import org.example.my.project.viewModel.AnimateListState.Uninitialized

class AppViewModel(
    private val getTopAnimeUseCase: GetTopAnimeUseCase,
) : ViewModel() {

    private val animateMutable = MutableStateFlow<AnimateListState>(Uninitialized)
    val animateState = animateMutable.asStateFlow().cStateFlow()

    init {
        loadMovies()
    }

    private fun loadMovies() {
        animateMutable.value = AnimateListState.Loading
        viewModelScope.launch {
            try {
                animateMutable.value = AnimateListState.Success(getTopAnimeUseCase.excuse(Unit).data)
            } catch (ex: Exception){
                ex.printStack()
                animateMutable.value = AnimateListState.Error(ex.message.orEmpty())
            }
        }
    }

    override fun onCleared() {
        viewModelScope.cancel()
        super.onCleared()
    }

}

sealed class AnimateListState {
    data class Success(val data: List<Anime>): AnimateListState()
    data class Error(val exceptionMessage: String): AnimateListState()
    data object Loading: AnimateListState()
    data object Uninitialized: AnimateListState()
}