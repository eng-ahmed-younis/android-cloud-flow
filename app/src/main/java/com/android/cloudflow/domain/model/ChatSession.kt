package com.android.cloudflow.domain.model

import java.util.UUID

data class ChatSession(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "New Chat",
    val messages: List<ChatMessage> = emptyList(),
    val selectedModel: GeminiModel = GeminiModel.GEMINI_3_8_FLASH,
    val systemInstruction: String = "You are CloudFlow AI, an advanced, expert, and friendly AI assistant. Provide clear, well-structured, and accurate answers in the language requested by the user (Arabic or English), utilizing formatting such as markdown when appropriate."
)
