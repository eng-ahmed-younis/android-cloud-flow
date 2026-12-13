package com.android.cloudflow.presentation.mvi

interface MviEffect {

    data class OnErrorDialog(val error: String) : MviEffect

    data class OnSuccessDialog(val success: String) : MviEffect

}
