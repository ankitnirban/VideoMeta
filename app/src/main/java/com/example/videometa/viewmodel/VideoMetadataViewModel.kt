package com.example.videometa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.videometa.data.VideoMetadata
import com.example.videometa.repository.VideoMetadataRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class VideoMetadataViewModel : ViewModel() {
    
    private val repository = VideoMetadataRepository()
    
    private val _uiState = MutableStateFlow(VideoMetadataUiState())
    val uiState: StateFlow<VideoMetadataUiState> = _uiState.asStateFlow()
    
    fun fetchVideoMetadata(videoId: String) {
        if (videoId.isBlank()) {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = "Please enter a video ID"
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getVideoMetadata(videoId).fold(
                onSuccess = { metadata ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        metadata = metadata,
                        error = null
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Failed to fetch video metadata"
                    )
                }
            )
        }
    }
    
    fun clearMetadata() {
        _uiState.value = VideoMetadataUiState()
    }
}

data class VideoMetadataUiState(
    val isLoading: Boolean = false,
    val metadata: VideoMetadata? = null,
    val error: String? = null
)
