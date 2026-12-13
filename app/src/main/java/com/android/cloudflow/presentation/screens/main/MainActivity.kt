package com.android.cloudflow.presentation.screens.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.cloudflow.presentation.screens.chatlist.ChatListScreen
import com.android.cloudflow.presentation.screens.chatlist.ChatListViewModel
import com.android.cloudflow.presentation.screens.chat.ChatScreen
import com.android.cloudflow.presentation.screens.chat.ChatViewModel
import com.android.cloudflow.presentation.theme.CloudFlowAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CloudFlowAITheme {
                val listViewModel: ChatListViewModel = viewModel()
                var currentSessionId by remember { mutableStateOf<String?>(null) }

                val session = currentSessionId?.let { id ->
                    listViewModel.viewState.sessions.find { it.id == id }
                }

                if (currentSessionId == null || session == null) {
                    ChatListScreen(
                        viewModel = listViewModel,
                        onOpenChat = { sessionId ->
                            currentSessionId = sessionId
                        }
                    )
                } else {
                    val chatViewModel: ChatViewModel = viewModel(
                        key = session.id,
                        factory = object : ViewModelProvider.Factory {
                            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                @Suppress("UNCHECKED_CAST")
                                return ChatViewModel(initialSession = session) as T
                            }
                        }
                    )

                    ChatScreen(
                        viewModel = chatViewModel,
                        onBack = {
                            val updatedSession = chatViewModel.viewState.session
                            val newSessions = listViewModel.viewState.sessions.map {
                                if (it.id == updatedSession.id) updatedSession else it
                            }
                            listViewModel.updateSessions(newSessions)
                            currentSessionId = null
                        }
                    )
                }
            }
        }
    }
}
