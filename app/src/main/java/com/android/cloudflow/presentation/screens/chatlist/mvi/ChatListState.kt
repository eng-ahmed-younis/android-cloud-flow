package com.android.cloudflow.presentation.screens.chatlist.mvi

import com.android.cloudflow.presentation.mvi.MviState
import com.android.cloudflow.domain.model.ChatSession

data class ChatListState(
    val sessions: List<ChatSession> = listOf(ChatSession()),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) : MviState
