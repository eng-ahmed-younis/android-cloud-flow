package com.android.cloudflow.presentation.screens.chat.mvi

import com.android.cloudflow.presentation.mvi.MviState
import com.android.cloudflow.domain.model.ChatSession

data class ChatState(
    val session: ChatSession = ChatSession(),
    val inputMessage: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) : MviState
