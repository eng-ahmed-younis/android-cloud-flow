package com.android.cloudflow.domain.model

sealed interface CurrentScreen {
    object ChatList : CurrentScreen
    data class ChatDetail(val sessionId: String) : CurrentScreen
}
