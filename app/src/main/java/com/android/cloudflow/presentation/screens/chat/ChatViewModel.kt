package com.android.cloudflow.presentation.screens.chat

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.android.cloudflow.data.repository.ChatRepositoryImpl
import com.android.cloudflow.domain.model.ChatMessage
import com.android.cloudflow.domain.model.ChatSession
import com.android.cloudflow.domain.usecase.SendMessageUseCase
import com.android.cloudflow.presentation.mvi.MviBaseViewModel
import com.android.cloudflow.presentation.screens.chat.mvi.ChatAction
import com.android.cloudflow.presentation.screens.chat.mvi.ChatIntent
import com.android.cloudflow.presentation.screens.chat.mvi.ChatReducer
import com.android.cloudflow.presentation.screens.chat.mvi.ChatState
import kotlinx.coroutines.launch
import java.util.UUID

class ChatViewModel(
    initialSession: ChatSession = ChatSession(),
    private val sendMessageUseCase: SendMessageUseCase = SendMessageUseCase(ChatRepositoryImpl())
) : MviBaseViewModel<ChatState, ChatAction, ChatIntent>(
    initialState = ChatState(session = initialSession),
    reducer = ChatReducer()
) {

    fun updateSession(session: ChatSession) {
        onAction(ChatAction.SetSession(session))
    }

    override fun handleIntent(intent: ChatIntent) {
        when (intent) {
            is ChatIntent.OnInputChanged -> {
                onAction(ChatAction.UpdateInput(intent.text))
            }
            is ChatIntent.SendMessage -> {
                if (intent.text.isBlank()) return
                val userMsg = ChatMessage(
                    id = UUID.randomUUID().toString(),
                    text = intent.text,
                    isFromUser = true
                )
                onAction(ChatAction.AddMessage(userMsg))
                onAction(ChatAction.SetLoading(true))

                val session = viewState.session
                val currentModel = session.selectedModel
                val systemInstruction = session.systemInstruction

                viewModelScope.launch {
                    try {
                        val aiResponseText = sendMessageUseCase(intent.text, currentModel, systemInstruction)
                        val aiMsg = ChatMessage(
                            id = UUID.randomUUID().toString(),
                            text = aiResponseText.ifBlank { "No response received." },
                            isFromUser = false
                        )
                        onAction(ChatAction.AddMessage(aiMsg))
                        onAction(ChatAction.SetLoading(false))
                    } catch (e: Exception) {
                        Log.e("ChatViewModel", "Exception caught while sending message", e)
                        val errorMsg = e.localizedMessage ?: e.message ?: e.javaClass.simpleName
                        onAction(ChatAction.SetError("Error: $errorMsg"))
                        onAction(ChatAction.SetLoading(false))
                    }
                }
            }
            is ChatIntent.UpdateSystemInstruction -> {
                onAction(ChatAction.SetSystemInstruction(intent.instruction))
            }
            is ChatIntent.SelectModel -> {
                onAction(ChatAction.SetSelectedModel(intent.model))
            }
            is ChatIntent.ClearError -> {
                onAction(ChatAction.SetError(null))
            }
        }
    }
}
