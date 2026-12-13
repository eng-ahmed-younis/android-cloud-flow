package com.android.cloudflow.domain.repository

import com.android.cloudflow.domain.model.GeminiModel

interface ChatRepository {
    suspend fun sendMessage(prompt: String, model: GeminiModel, systemInstruction: String): String
}
