package com.android.cloudflow.presentation.screens.chat.mvi

import com.android.cloudflow.presentation.mvi.Reducer

class ChatReducer : Reducer<ChatAction, ChatState> {
    override fun reduce(action: ChatAction, state: ChatState): ChatState {
        return when (action) {
            is ChatAction.SetSession -> state.copy(session = action.session)
            is ChatAction.UpdateInput -> state.copy(inputMessage = action.text)
            is ChatAction.AddMessage -> state.copy(
                session = state.session.copy(messages = state.session.messages + action.message),
                inputMessage = ""
            )
            is ChatAction.SetLoading -> state.copy(isLoading = action.isLoading)
            is ChatAction.SetSystemInstruction -> state.copy(
                session = state.session.copy(systemInstruction = action.instruction)
            )
            is ChatAction.SetSelectedModel -> state.copy(
                session = state.session.copy(selectedModel = action.model)
            )
            is ChatAction.SetError -> state.copy(errorMessage = action.error)
        }
    }
}
