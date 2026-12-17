package com.example.petemuan14.view.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petemuan14.modeldata.DetailSiswa
import com.example.petemuan14.modeldata.toDetailSiswa
import com.example.petemuan14.repositori.RepositorySiswa
import com.example.petemuan14.view.route.DestinasiDetail
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DetailsUiState {
    data class Success(val detailSiswa: DetailSiswa) : DetailsUiState
    object Error : DetailsUiState
    object Loading : DetailsUiState
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    private val siswaId: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    val uiState: StateFlow<DetailsUiState> = flow<DetailsUiState> {
        val siswa = repositorySiswa.getSiswaById(siswaId)
        if (siswa != null) {
            emit(DetailsUiState.Success(siswa.toDetailSiswa()))
        } else {
            emit(DetailsUiState.Error)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DetailsUiState.Loading
    )

    fun deleteSiswa() {
        viewModelScope.launch {
            repositorySiswa.deleteSiswa(siswaId)
        }
    }
}
