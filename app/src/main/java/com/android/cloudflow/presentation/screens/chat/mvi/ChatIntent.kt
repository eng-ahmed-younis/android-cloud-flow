package com.android.cloudflow.presentation.screens.chat.mvi

import com.android.cloudflow.presentation.mvi.MviIntent
import com.android.cloudflow.domain.model.GeminiModel

sealed interface ChatIntent : MviIntent {
    data class OnInputChanged(val text: String) : ChatIntent
    data class SendMessage(val text: String) : ChatIntent
    data class UpdateSystemInstruction(val instruction: String) : ChatIntent
    data class SelectModel(val model: GeminiModel) : ChatIntent
    object ClearError : ChatIntent
}
