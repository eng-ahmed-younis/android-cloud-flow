package com.android.cloudflow.presentation.screens.chatlist.mvi

import com.android.cloudflow.presentation.mvi.Reducer

class ChatListReducer : Reducer<ChatListAction, ChatListState> {
    override fun reduce(action: ChatListAction, state: ChatListState): ChatListState {
        return when (action) {
            is ChatListAction.SetSessions -> state.copy(sessions = action.sessions)
            is ChatListAction.SetError -> state.copy(errorMessage = action.error)
        }
    }
}
