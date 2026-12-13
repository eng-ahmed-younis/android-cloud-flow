package com.android.cloudflow.presentation.screens.chatlist.mvi

import com.android.cloudflow.presentation.mvi.MviAction
import com.android.cloudflow.domain.model.ChatSession

sealed interface ChatListAction : MviAction {
    data class SetSessions(val sessions: List<ChatSession>) : ChatListAction
    data class SetError(val error: String?) : ChatListAction
}
