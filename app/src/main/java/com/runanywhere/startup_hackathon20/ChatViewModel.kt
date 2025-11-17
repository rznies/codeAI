package com.runanywhere.startup_hackathon20

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.runanywhere.sdk.public.RunAnywhere
import com.runanywhere.sdk.public.extensions.listAvailableModels
import com.runanywhere.sdk.models.ModelInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Simple Message Data Class
data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val hasCode: Boolean = false  // Flag for code formatting
)

// ViewModel
class ChatViewModel : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _availableModels = MutableStateFlow<List<ModelInfo>>(emptyList())
    val availableModels: StateFlow<List<ModelInfo>> = _availableModels

    private val _downloadProgress = MutableStateFlow<Float?>(null)
    val downloadProgress: StateFlow<Float?> = _downloadProgress

    private val _currentModelId = MutableStateFlow<String?>(null)
    val currentModelId: StateFlow<String?> = _currentModelId

    private val _statusMessage = MutableStateFlow<String>("Initializing...")
    val statusMessage: StateFlow<String> = _statusMessage

    // CodeAIde specific state
    private val _selectedMode = MutableStateFlow(TeachingMode.EXPLAIN)
    val selectedMode: StateFlow<TeachingMode> = _selectedMode

    private val _selectedLanguage = MutableStateFlow(ProgrammingLanguage.PYTHON)
    val selectedLanguage: StateFlow<ProgrammingLanguage> = _selectedLanguage

    init {
        loadAvailableModels()
    }

    private fun loadAvailableModels() {
        viewModelScope.launch {
            try {
                val models = listAvailableModels()
                _availableModels.value = models
                _statusMessage.value = "Mode: ${_selectedMode.value.displayName} | Language: ${_selectedLanguage.value.displayName}"
            } catch (e: Exception) {
                _statusMessage.value = "Error loading models: ${e.message}"
            }
        }
    }

    fun downloadModel(modelId: String) {
        viewModelScope.launch {
            try {
                _statusMessage.value = "Downloading model..."
                RunAnywhere.downloadModel(modelId).collect { progress ->
                    _downloadProgress.value = progress
                    _statusMessage.value = "Downloading: ${(progress * 100).toInt()}%"
                }
                _downloadProgress.value = null
                _statusMessage.value = "Download complete! Please load the model."
            } catch (e: Exception) {
                _statusMessage.value = "Download failed: ${e.message}"
                _downloadProgress.value = null
            }
        }
    }

    fun loadModel(modelId: String) {
        viewModelScope.launch {
            try {
                _statusMessage.value = "Loading model..."
                val success = RunAnywhere.loadModel(modelId)
                if (success) {
                    _currentModelId.value = modelId
                    _statusMessage.value = "Model loaded! Ready to chat."
                } else {
                    _statusMessage.value = "Failed to load model"
                }
            } catch (e: Exception) {
                _statusMessage.value = "Error loading model: ${e.message}"
            }
        }
    }

    fun sendMessage(text: String) {
        if (_currentModelId.value == null) {
            _statusMessage.value = "Please load a model first"
            return
        }

        // Add user message
        _messages.value += ChatMessage(text, isUser = true, hasCode = CodeFormatter.looksLikeCode(text))

        viewModelScope.launch {
            _isLoading.value = true

            try {
                // Format prompt based on selected mode and language
                val formattedPrompt = PromptTemplates.formatUserPrompt(
                    mode = _selectedMode.value,
                    language = _selectedLanguage.value,
                    userInput = text
                )

                // Generate response with streaming
                var assistantResponse = ""
                RunAnywhere.generateStream(formattedPrompt).collect { token ->
                    assistantResponse += token

                    // Update assistant message in real-time
                    val currentMessages = _messages.value.toMutableList()
                    val hasCode = CodeFormatter.hasCodeBlocks(assistantResponse) ||
                                 CodeFormatter.looksLikeCode(assistantResponse)

                    if (currentMessages.lastOrNull()?.isUser == false) {
                        currentMessages[currentMessages.lastIndex] =
                            ChatMessage(assistantResponse, isUser = false, hasCode = hasCode)
                    } else {
                        currentMessages.add(ChatMessage(assistantResponse, isUser = false, hasCode = hasCode))
                    }
                    _messages.value = currentMessages
                }
            } catch (e: Exception) {
                _messages.value += ChatMessage("Error: ${e.message}", isUser = false)
            }

            _isLoading.value = false
        }
    }

    fun setMode(mode: TeachingMode) {
        _selectedMode.value = mode
        _statusMessage.value = "Mode: ${mode.displayName} | Language: ${_selectedLanguage.value.displayName}"
    }

    fun setLanguage(language: ProgrammingLanguage) {
        _selectedLanguage.value = language
        _statusMessage.value = "Mode: ${_selectedMode.value.displayName} | Language: ${language.displayName}"
    }

    fun clearChat() {
        _messages.value = emptyList()
    }

    fun refreshModels() {
        loadAvailableModels()
    }
}
