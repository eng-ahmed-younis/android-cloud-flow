package com.android.cloudflow.presentation.screens.chat.mvi

import com.android.cloudflow.presentation.mvi.MviAction
import com.android.cloudflow.domain.model.ChatSession
import com.android.cloudflow.domain.model.ChatMessage
import com.android.cloudflow.domain.model.GeminiModel

sealed interface ChatAction : MviAction {
    data class SetSession(val session: ChatSession) : ChatAction
    data class UpdateInput(val text: String) : ChatAction
    data class AddMessage(val message: ChatMessage) : ChatAction
    data class SetLoading(val isLoading: Boolean) : ChatAction
    data class SetSystemInstruction(val instruction: String) : ChatAction
    data class SetSelectedModel(val model: GeminiModel) : ChatAction
    data class SetError(val error: String?) : ChatAction
}
