
package com.example.ternakku.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HewanUiState(
    val isLoading: Boolean = false,
    val hewanList: List<Hewan> = emptyList(),
    val selectedHewan: Hewan? = null,
    val message: String = "",
    val isSuccess: Boolean = false
)

class HewanViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = HewanRepository(
        application.applicationContext
    )

    private val _uiState = MutableStateFlow(HewanUiState())
    val uiState: StateFlow<HewanUiState> = _uiState

    // GET SEMUA HEWAN
    fun getAllHewan() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            repository.getAllHewan()
                .onSuccess { data ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        hewanList = data,
                        message = "",
                        isSuccess = true
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = error.message ?: "Gagal mengambil data hewan",
                        isSuccess = false
                    )
                }
        }
    }

    // GET DETAIL HEWAN
    fun getHewanById(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            repository.getHewanById(id)
                .onSuccess { data ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        selectedHewan = data,
                        message = "",
                        isSuccess = true
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = error.message ?: "Data hewan tidak ditemukan",
                        isSuccess = false
                    )
                }
        }
    }

    // TAMBAH HEWAN
    fun createHewan(request: HewanRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            repository.createHewan(request)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Data hewan berhasil ditambahkan",
                        isSuccess = true
                    )

                    getAllHewan()
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = error.message ?: "Gagal menambahkan hewan",
                        isSuccess = false
                    )
                }
        }
    }

    // EDIT HEWAN

    fun updateHewan(
        id: Int,
        request: HewanRequest
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            repository.updateHewan(id, request)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Data hewan berhasil diperbarui",
                        isSuccess = true
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = error.message ?: "Gagal memperbarui hewan",
                        isSuccess = false
                    )
                }
        }
    }

    // HAPUS HEWAN

    fun deleteHewan(
        id: Int,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            repository.deleteHewan(id)
                .onSuccess { message ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = message,
                        isSuccess = true
                    )

                    onSuccess()
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = error.message
                            ?: "Gagal menghapus hewan",
                        isSuccess = false
                    )
                }
        }
    }

    // RESET PESAN
    fun resetMessage() {
        _uiState.value = _uiState.value.copy(
            message = "",
            isSuccess = false
        )
    }
}
