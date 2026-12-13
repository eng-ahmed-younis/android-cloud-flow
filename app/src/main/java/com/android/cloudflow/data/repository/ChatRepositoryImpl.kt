package com.android.cloudflow.data.repository

import com.android.cloudflow.data.datasource.GeminiService
import com.android.cloudflow.domain.repository.ChatRepository
import com.android.cloudflow.domain.model.GeminiModel

class ChatRepositoryImpl(
    private val geminiService: GeminiService = GeminiService()
) : ChatRepository {
    override suspend fun sendMessage(prompt: String, model: GeminiModel, systemInstruction: String): String {
        return geminiService.generateContent(prompt, model, systemInstruction)
    }
}
