package com.example.petemuan14.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petemuan14.modeldata.DetailSiswa
import com.example.petemuan14.modeldata.UIStateSiswa
import com.example.petemuan14.modeldata.toDataSiswa
import com.example.petemuan14.modeldata.toUiStateSiswa
import com.example.petemuan14.repositori.RepositorySiswa
import com.example.petemuan14.view.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var siswaUiState by mutableStateOf(UIStateSiswa())
        private set

    private val siswaId: Long = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            val siswa = repositorySiswa.getSiswaById(siswaId)
            if (siswa != null) {
                siswaUiState = siswa.toUiStateSiswa(true)
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        siswaUiState = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validateInput(detailSiswa)
        )
    }

    private fun validateInput(uiState: DetailSiswa = siswaUiState.detailSiswa): Boolean {
        return uiState.nama.isNotBlank() && uiState.alamat.isNotBlank() && uiState.telpon.isNotBlank()
    }

    suspend fun updateSiswa() {
        if (validateInput()) {
            repositorySiswa.updateSiswa(siswaUiState.detailSiswa.toDataSiswa())
        }
    }
}
