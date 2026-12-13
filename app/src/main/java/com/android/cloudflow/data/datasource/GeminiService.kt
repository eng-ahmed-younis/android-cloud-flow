package com.android.cloudflow.data.datasource

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.android.cloudflow.domain.model.GeminiModel

/**
 * Service for interacting with Firebase AI.
 * ملاحظة: اسم الـ Model المستخدم مطابق للمثال الحالي في توثيق Firebase الرسمي.
 */
class GeminiService {

    // generateContent(): Send a prompt to the model with specified GeminiModel, system instruction, and configuration
    suspend fun generateContent(
        prompt: String,
        modelEnum: GeminiModel = GeminiModel.GEMINI_3_8_FLASH,
        systemInstructionText: String = "You are CloudFlow AI, an advanced, expert, and friendly AI assistant."
    ): String {
        try {
            Log.d("GeminiService", "Sending prompt to Gemini (${modelEnum.modelName}) with system instruction: $systemInstructionText")
            
            val model = Firebase.ai(
                // GenerativeBackend.googleAI(): Select Gemini Developer API
                backend = GenerativeBackend.googleAI()
            ).generativeModel(
                // generativeModel(): Select the AI model
                modelName = modelEnum.modelName,
                // System Instruction taken dynamically from UI/session
                systemInstruction = content {
                    text(systemInstructionText)
                },
                // Model generation configuration for creativity and token limits
                generationConfig = generationConfig {
                    temperature = 0.7f
                    maxOutputTokens = 2048
                }
            )

            val response = model.generateContent(prompt)
            // response.text: Extract the generated text
            Log.d("GeminiService", "Received response: ${response.text}")
            return response.text.orEmpty()
        } catch (e: Exception) {
            Log.e("GeminiService", "Error generating content", e)
            throw e
        }
    }
}
