package com.android.cloudflow.presentation.screens.chatlist

import com.android.cloudflow.domain.model.ChatSession
import com.android.cloudflow.domain.model.GeminiModel
import com.android.cloudflow.presentation.mvi.MviBaseViewModel
import com.android.cloudflow.presentation.screens.chatlist.mvi.ChatListAction
import com.android.cloudflow.presentation.screens.chatlist.mvi.ChatListIntent
import com.android.cloudflow.presentation.screens.chatlist.mvi.ChatListReducer
import com.android.cloudflow.presentation.screens.chatlist.mvi.ChatListState
import java.util.UUID

class ChatListViewModel : MviBaseViewModel<ChatListState, ChatListAction, ChatListIntent>(
    initialState = ChatListState(),
    reducer = ChatListReducer()
) {

    fun createChatSession(onSessionCreated: (String) -> Unit) {
        val lastSession = viewState.sessions.lastOrNull()
        val newSession = ChatSession(
            id = UUID.randomUUID().toString(),
            title = "Chat ${viewState.sessions.size + 1}",
            selectedModel = lastSession?.selectedModel ?: GeminiModel.GEMINI_3_8_FLASH,
            systemInstruction = lastSession?.systemInstruction ?: "You are CloudFlow AI, an advanced, expert, and friendly AI assistant."
        )
        val updatedSessions = viewState.sessions + newSession
        onAction(ChatListAction.SetSessions(updatedSessions))
        onSessionCreated(newSession.id)
    }

    fun deleteSession(sessionId: String) {
        if (viewState.sessions.size <= 1) return
        val updatedSessions = viewState.sessions.filter { it.id != sessionId }
        onAction(ChatListAction.SetSessions(updatedSessions))
    }

    fun updateSessions(sessions: List<ChatSession>) {
        onAction(ChatListAction.SetSessions(sessions))
    }

    override fun handleIntent(intent: ChatListIntent) {
        when (intent) {
            is ChatListIntent.CreateNewChat -> {}
            is ChatListIntent.DeleteSession -> deleteSession(intent.sessionId)
            is ChatListIntent.SelectDefaultModel -> {}
            is ChatListIntent.ClearError -> onAction(ChatListAction.SetError(null))
        }
    }
}
