package com.android.cloudflow.presentation.screens.chat.mvi

import com.android.cloudflow.presentation.mvi.MviEffect

sealed interface ChatEffect : MviEffect {
    data class ShowToast(val message: String) : ChatEffect
}