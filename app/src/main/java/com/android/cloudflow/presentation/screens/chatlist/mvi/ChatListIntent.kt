package com.android.cloudflow.presentation.screens.chatlist.mvi

import com.android.cloudflow.presentation.mvi.MviIntent
import com.android.cloudflow.domain.model.GeminiModel

sealed interface ChatListIntent : MviIntent {
    object CreateNewChat : ChatListIntent
    data class DeleteSession(val sessionId: String) : ChatListIntent
    data class SelectDefaultModel(val model: GeminiModel) : ChatListIntent
    object ClearError : ChatListIntent
}
