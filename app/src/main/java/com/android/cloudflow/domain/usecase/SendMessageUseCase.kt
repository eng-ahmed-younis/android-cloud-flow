package com.android.cloudflow.domain.usecase

import com.android.cloudflow.domain.repository.ChatRepository
import com.android.cloudflow.domain.model.GeminiModel

class SendMessageUseCase(
    private val chatRepository: ChatRepository
) {
    suspend operator fun invoke(prompt: String, model: GeminiModel, systemInstruction: String): String {
        return chatRepository.sendMessage(prompt, model, systemInstruction)
    }
}
